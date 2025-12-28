package com.wisevra.repository;

import com.wisevra.domain.CompletedLesson;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.time.LocalDateTime;

import org.springframework.data.r2dbc.repository.Query;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CompletedLessonRepository extends ReactiveCrudRepository<CompletedLesson, String> {
    @Query("SELECT * FROM completed_lessons WHERE user_id = :userId AND lesson_id = :lessonId LIMIT 1")
    Mono<CompletedLesson> findByUserIdAndLessonId(String userId, String lessonId);

    @Query("DELETE FROM completed_lessons WHERE user_id = :userId AND id = :completedLessonId")
    Mono<Void> deleteByUserIdAndId(String userId, String completedLessonId);

    @Query("SELECT * FROM completed_lessons WHERE user_id = :userId AND course_id = :courseId ")
    Flux<CompletedLesson> findByUserIdAndCourseId(String userId, String courseId);

    @Query("INSERT INTO  completed_lessons (id, lesson_id, course_id, user_id, created_at, updated_at) VALUES (:id, :lessonId, :courseId, :userId, :createdAt, :updatedAt)")
    Mono<Void> insertCompletedLesson(String id, String lessonId, String courseId, String userId, LocalDateTime  createdAt, LocalDateTime  updatedAt);
}
