package com.wisevra.repository;

import com.wisevra.domain.Comment;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.r2dbc.repository.Query;
import reactor.core.publisher.Flux;

public interface CommentRepository extends ReactiveCrudRepository<Comment, String> {
    @Query("SELECT * FROM comment WHERE lesson_id = :lesson_id ORDER BY created_at ASC")
    Flux<Comment> findByLessonId(String lesson_id);
}
