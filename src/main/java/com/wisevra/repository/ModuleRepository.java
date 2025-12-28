package com.wisevra.repository;

import com.wisevra.domain.Module;

import java.util.List;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ModuleRepository extends ReactiveCrudRepository<Module, String> {
    Flux<Module> findByCourseId(String courseId);

    @Query("SELECT * FROM module WHERE course_id IN (:courseIds)")
    Flux<Module> findByCourseIdIn(List<String> courseIds);
}
