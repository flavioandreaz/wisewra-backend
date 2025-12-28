package com.wisevra.controller;

import com.wisevra.dto.CompletedLessonDTO;
import com.wisevra.response.CompletedLessonResponse;
import com.wisevra.service.CompletedLessonService;
import lombok.RequiredArgsConstructor;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/users/{userId}/completed-lessons")
@RequiredArgsConstructor
public class CompletedLessonController {
    private final CompletedLessonService completedLessonService;

    // POST /users/{userId}/completed-lessons
    @PostMapping
    public Mono<ResponseEntity<CompletedLessonResponse>> createCompletedLesson(
            @PathVariable String userId,
            @RequestBody CompletedLessonDTO request) {
        return completedLessonService.createCompletedLesson(userId, request)
            .map(response -> ResponseEntity
                .created(URI.create("/users/" + userId + "/completed-lessons/" + response.getLessonId()))
                .body(response)
            );
    }

    // GET /users/{userId}/completed-lessons/{lessonId}
    @GetMapping("/{lessonId}")
    public Mono<ResponseEntity<CompletedLessonResponse>> getCompletedLessonByLessonId(@PathVariable String userId, @PathVariable String lessonId) {
        return completedLessonService.getCompletedLessonByLessonId(userId, lessonId)
            .map(ResponseEntity::ok)
            .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // DELETE /users/{userId}/completed-lessons/{completedLessonId}
   @DeleteMapping("/{completedLessonId}")
    public Mono<ResponseEntity<Void>> deleteCompletedLesson(@PathVariable String userId, @PathVariable String completedLessonId) {
        return completedLessonService.deleteCompletedLesson(userId, completedLessonId)
            .thenReturn(ResponseEntity.noContent().build());
    }

    // GET /users/{userId}/completed-lessons?courseId={courseId}
    @GetMapping
    public Mono<ResponseEntity<Flux<CompletedLessonResponse>>> getCompletedLessonsByCourse(@PathVariable String userId, @RequestParam String courseId) {
        Flux<CompletedLessonResponse> lessons = completedLessonService.getCompletedLessonsByCourse(userId, courseId);
        return lessons.hasElements()
            .map(has -> has ? ResponseEntity.ok(lessons) : ResponseEntity.ok(Flux.empty()));
    }
}
