package com.wisevra.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class RedisJsonService {

    private final ReactiveRedisTemplate<String, String> redisTemplate;
    private final ObjectMapper objectMapper;

    @Autowired
    public RedisJsonService(ReactiveRedisTemplate<String, String> redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public <T> Mono<Boolean> saveAsJson(String key, T value) {
        try {
            String json = objectMapper.writeValueAsString(value);
            return redisTemplate.opsForValue().set(key, json);
        } catch (Exception e) {
            return Mono.error(e);
        }
    }

    public <T> Mono<T> getFromJson(String key, Class<T> clazz) {
        return redisTemplate.opsForValue().get(key)
                .flatMap(json -> {
                    try {
                        return Mono.just(objectMapper.readValue(json, clazz));
                    } catch (Exception e) {
                        return Mono.error(e);
                    }
                });
    }

    public <T> Mono<T> getFromJson(String key, TypeReference<T> typeRef) {
        return redisTemplate.opsForValue().get(key)
                .flatMap(json -> {
                    try {
                        return Mono.just(objectMapper.readValue(json, typeRef));
                    } catch (Exception e) {
                        return Mono.error(e);
                    }
                });
    }
}