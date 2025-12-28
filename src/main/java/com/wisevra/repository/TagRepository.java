package com.wisevra.repository;
import com.wisevra.domain.Tag;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.List;

import org.springframework.data.r2dbc.repository.Query;
import reactor.core.publisher.Flux;

public interface TagRepository extends ReactiveCrudRepository<Tag, String> {
	@Query("SELECT t.*, ct.course_id FROM tag t JOIN course_tag ct ON t.id = ct.tag_id WHERE ct.course_id = :courseId")
	Flux<Tag> findTagsByCourseId(String courseId);

	@Query("SELECT t.id, t.name, ct.course_id FROM tag t JOIN course_tag ct ON t.id = ct.tag_id WHERE ct.course_id IN (:courseIds)")
	Flux<io.r2dbc.spi.Row> findTagsByCourseIdIn(List<String> courseIds);
}
