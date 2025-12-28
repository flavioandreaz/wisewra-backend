package com.wisevra.cache;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ReactiveCacheable {
    String cacheName();
    String key();
    long ttlSeconds() default 600;
}
