package com.wisevra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.ReactiveRedisConnectionFactory;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {
    @Bean
    @org.springframework.context.annotation.Primary
    public ReactiveRedisTemplate<String, String> reactiveRedisTemplate(ReactiveRedisConnectionFactory factory) {
        RedisSerializationContext<String, String> context = RedisSerializationContext
            .<String, String>newSerializationContext(new StringRedisSerializer())
            .value(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
            .build();
        return new ReactiveRedisTemplate<>(factory, context);
    }

    // Bean para compatibilidade com ReactiveCacheAspect
    @Bean
    public ReactiveRedisTemplate<String, Object> reactiveRedisTemplateObject(ReactiveRedisConnectionFactory factory) {
        RedisSerializationContext<String, Object> context = RedisSerializationContext
            .<String, Object>newSerializationContext(new StringRedisSerializer())
            .value((RedisSerializationContext.SerializationPair<Object>) (RedisSerializationContext.SerializationPair<?>) RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
            .build();
        return new ReactiveRedisTemplate<>(factory, context);
    }
}
