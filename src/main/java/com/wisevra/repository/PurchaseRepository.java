package com.wisevra.repository;

import com.wisevra.domain.Purchase;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PurchaseRepository extends ReactiveCrudRepository<Purchase, String> {
    Flux<Purchase> findByUserId(String userId);
    Flux<Purchase> findByCourseId(String courseId);
    Mono<Boolean> existsByUserIdAndCourseId(String userId, String courseId);
}