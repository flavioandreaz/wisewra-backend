package com.wisevra.repository;

import com.wisevra.domain.Course;
import com.wisevra.enums.CourseStatusEnum;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CourseRepository extends ReactiveCrudRepository<Course, String> {
    Flux<Course> findByStatus(CourseStatusEnum status);
    Flux<Course> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title, String description);
    public Mono<Course> findBySlug(String slug);
}
