package com.wisevra.cache;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.core.ReactiveValueOperations;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.lang.reflect.Method;
import java.time.Duration;

@Slf4j
@Aspect
@Component
@Order(1)
public class ReactiveCacheAspect {
    @Autowired
    private ReactiveRedisTemplate<String, String> redisTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Around("@annotation(com.wisevra.cache.ReactiveCacheable)")
    public Object cacheReactive(ProceedingJoinPoint pjp) {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        Method method = signature.getMethod();
        ReactiveCacheable annotation = method.getAnnotation(ReactiveCacheable.class);
        String cacheName = annotation.cacheName();
        String key = buildKey(annotation.key(), pjp.getArgs());
        long ttl = annotation.ttlSeconds();
        String redisKey = cacheName + ":" + key;
        ReactiveValueOperations<String, String> ops = redisTemplate.opsForValue();

        Class<?> returnType = signature.getReturnType();
        if (Mono.class.isAssignableFrom(returnType)) {
            // Mono<T>
            TypeReference<?> typeRef = getMonoTypeReference(signature);
            return ops.get(redisKey)
                .flatMap(json -> {
                    try {
                        Object value = objectMapper.readValue(json, typeRef);
                        return Mono.just(value);
                    } catch (Exception e) {
                        return Mono.error(e);
                    }
                })
                .switchIfEmpty(
                    Mono.defer(() -> {
                        try {
                            Mono<?> result = (Mono<?>) pjp.proceed();
                            return result.flatMap(val -> {
                                try {
                                    String json = objectMapper.writeValueAsString(val);
                                    return ops.set(redisKey, json, Duration.ofSeconds(ttl)).thenReturn(val);
                                } catch (Exception e) {
                                    return Mono.error(e);
                                }
                            });
                        } catch (Throwable e) {
                            return Mono.error(e);
                        }
                    })
                );
        } else if (Flux.class.isAssignableFrom(returnType)) {
            // Flux<T> (serializa como List<T>)
            TypeReference<?> typeRef = getFluxTypeReference(signature);
            return ops.get(redisKey)
                .flatMapMany(json -> {
                    try {
                        Object value = objectMapper.readValue(json, typeRef);
                        if (value instanceof Iterable<?> iterable) {
                            return Flux.fromIterable(iterable).cast(Object.class);
                        } else {
                            return Flux.error(new IllegalStateException("Cached value is not iterable"));
                        }
                    } catch (Exception e) {
                        return Flux.error(e);
                    }
                })
                .switchIfEmpty(
                    Flux.defer(() -> {
                        try {
                            Flux<?> result = (Flux<?>) pjp.proceed();
                            return result.collectList().flatMapMany(list -> {
                                try {
                                    String json = objectMapper.writeValueAsString(list);
                                    return ops.set(redisKey, json, Duration.ofSeconds(ttl)).thenMany(Flux.fromIterable(list).cast(Object.class));
                                } catch (Exception e) {
                                    return Flux.error(e);
                                }
                            });
                        } catch (Throwable e) {
                            return Flux.error(e);
                        }
                    })
                );
        } else {
            // Not reactive, just proceed
            try {
                return pjp.proceed();
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }

    }

    // Helpers para obter TypeReference do retorno
    private TypeReference<?> getMonoTypeReference(MethodSignature signature) {
        java.lang.reflect.Type genericReturnType = signature.getMethod().getGenericReturnType();
        if (genericReturnType instanceof java.lang.reflect.ParameterizedType pt) {
            java.lang.reflect.Type[] args = pt.getActualTypeArguments();
            if (args.length == 1) {
                return new TypeReference<>() {
                    @Override
                    public java.lang.reflect.Type getType() {
                        return args[0];
                    }
                };
            }
        }
        return new TypeReference<Object>() {};
    }

    private TypeReference<?> getFluxTypeReference(MethodSignature signature) {
        // Não é possível criar TypeReference<List<T>> com tipo genérico puro em tempo de execução sem libs extras,
        // então usamos List<Object> para desserialização genérica.
        return new TypeReference<java.util.List<Object>>() {};
    
    }

    private String buildKey(String keyExpression, Object[] args) {
        // Suporta {#param}, {0} e {#all}
        String key = keyExpression;
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        String methodName = null;
        String className = null;
        if (stack.length > 2) {
            for (int i = 2; i < stack.length; i++) {
                if (stack[i].getClassName().equals(this.getClass().getName()) && stack[i].getMethodName().equals("cacheReactive")) {
                    if (i + 1 < stack.length) {
                        className = stack[i + 1].getClassName();
                        methodName = stack[i + 1].getMethodName();
                        break;
                    }
                }
            }
        }
        java.lang.reflect.Parameter[] params = new java.lang.reflect.Parameter[0];
        if (className != null && methodName != null) {
            try {
                Class<?> clazz = Class.forName(className);
                for (Method m : clazz.getDeclaredMethods()) {
                    if (m.getName().equals(methodName) && m.getParameterCount() == args.length) {
                        params = m.getParameters();
                        break;
                    }
                }
            } catch (Exception ignored) {}
        }
        // {#all} substitui por todos os argumentos separados por :
        if (key.contains("{#all}")) {
            StringBuilder all = new StringBuilder();
            for (int i = 0; i < args.length; i++) {
                if (i > 0) all.append(":");
                all.append(args[i]);
            }
            key = key.replace("{#all}", all.toString());
        }
        // {#param1, #param2, ...} => valores separados por :
        java.util.regex.Pattern multiParam = java.util.regex.Pattern.compile("\\{#([a-zA-Z0-9_, #]+)\\}");
        java.util.regex.Matcher matcher = multiParam.matcher(key);
        while (matcher.find()) {
            String group = matcher.group(1);
            String[] paramNames = group.split(",");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < paramNames.length; i++) {
                String pname = paramNames[i].trim();
                // Remove # se presente
                if (pname.startsWith("#")) pname = pname.substring(1);
                // Busca valor do parâmetro
                String value = "";
                for (int j = 0; j < params.length; j++) {
                    if (params[j].getName().equals(pname)) {
                        value = String.valueOf(args[j]);
                        break;
                    }
                }
                if (i > 0) sb.append(":");
                sb.append(value);
            }
            key = key.replace(matcher.group(0), sb.toString());
        }
        // Substitui {#param} e {0}
        for (int i = 0; i < args.length; i++) {
            if (params.length > i) {
                String pname = params[i].getName();
                key = key.replace("{#" + pname + "}", String.valueOf(args[i]));
            }
            key = key.replace("{" + i + "}", String.valueOf(args[i]));
        }
        return key;
    }
}
