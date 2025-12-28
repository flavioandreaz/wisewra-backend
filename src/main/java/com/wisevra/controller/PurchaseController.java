package com.wisevra.controller;

import com.wisevra.response.PurchaseResponse;
import com.wisevra.service.PurchaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/purchases")
@RequiredArgsConstructor
public class PurchaseController {
    private final PurchaseService purchaseService;

    @GetMapping("/user/{userId}")
    public Flux<PurchaseResponse> getByUserId(@PathVariable String userId) {
        return purchaseService.findByUserId(userId);
    }

    @GetMapping("/course/{courseId}")
    public Flux<PurchaseResponse> getByCourseId(@PathVariable String courseId) {
        return purchaseService.findByCourseId(courseId);
    }

    @GetMapping("/exists/{userId}/{courseId}")
    public Mono<Boolean> existsByUserIdAndCourseId(@PathVariable String userId, @PathVariable String courseId) {
        return purchaseService.existsByUserIdAndCourseId(userId, courseId);
    }
}
