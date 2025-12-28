package com.wisevra.repository;

import com.wisevra.domain.Course;
import com.wisevra.enums.CourseStatusEnum;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.List;

import org.springframework.data.r2dbc.repository.Query;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CourseRepository extends ReactiveCrudRepository<Course, String> {
    Flux<Course> findByStatus(CourseStatusEnum status);
    Flux<Course> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title, String description);
    Mono<Course> findBySlug(String slug);

    @Query("SELECT DISTINCT c.* FROM course c " +
        "JOIN course_tag ct ON c.id = ct.course_id " +
        "JOIN tag t ON ct.tag_id = t.id " +
        "WHERE (:status IS NULL OR c.status = CAST(:status AS course_status)) " +
        "AND (:query IS NULL OR c.title ILIKE '%' || :query || '%') " +
        "AND t.name IN (:tags) " +
        "LIMIT :size OFFSET :offset")
    Flux<Course> findCoursesWithTags(CourseStatusEnum status, String query, List<String> tags, int size, int offset);

    @Query("SELECT DISTINCT c.* FROM course c " +
        "WHERE (:status IS NULL OR c.status = CAST(:status AS course_status)) " +
        "AND (:query IS NULL OR c.title ILIKE '%' || :query || '%') " +
        "LIMIT :size OFFSET :offset")
    Flux<Course> findCoursesWithoutTags(CourseStatusEnum status, String query, int size, int offset);
}
