package com.wisevra.service;

import com.wisevra.repository.PurchaseRepository;
import com.wisevra.response.PurchaseResponse;
import com.wisevra.mapper.PurchaseMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class PurchaseService {
    private final PurchaseRepository purchaseRepository;
    private final PurchaseMapper purchaseMapper;


    public Flux<PurchaseResponse> findByUserId(String userId) {
        return purchaseRepository.findByUserId(userId)
                .map(purchaseMapper::toResponse);
    }

    public Flux<PurchaseResponse> findByCourseId(String courseId) {
        return purchaseRepository.findByCourseId(courseId)
                .map(purchaseMapper::toResponse);
    }

    public Mono<Boolean> existsByUserIdAndCourseId(String userId, String courseId) {
        return purchaseRepository.existsByUserIdAndCourseId(userId, courseId);
    }
}
