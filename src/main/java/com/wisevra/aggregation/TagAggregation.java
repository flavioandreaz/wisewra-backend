package com.wisevra.aggregation;

import com.wisevra.repository.TagRepository;
import com.wisevra.domain.Course;
import com.wisevra.domain.Tag;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.stream.Collectors;


import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class TagAggregation {
	private final TagRepository tagRepository;

	// Agrega tags diretamente em um Course e retorna o Course atualizado
	public reactor.core.publisher.Mono<com.wisevra.domain.Course> aggregateTagsOnCourse(com.wisevra.domain.Course course) {
		return aggregateTags(course).map(updated -> updated);
	}

	// Permite uso funcional: .flatMap(tagAggregation.aggregateTagsOnCourseFn())
	public java.util.function.Function<com.wisevra.domain.Course, reactor.core.publisher.Mono<com.wisevra.domain.Course>> aggregateTagsOnCourseFn() {
		return this::aggregateTagsOnCourse;
	}

	public Mono<Course> aggregateTags(Course course) {
		return tagRepository.findTagsByCourseIdIn(List.of(course.getId()))
			.collectList()
			.map(results -> {
				List<Tag> tags = results.stream()
					.map(row -> {
						String id = row.get("id", String.class);
						String name = row.get("name", String.class);
						// course_id se precisar
						Tag tag = Tag.builder().id(id).name(name).build();
						return tag;
					})
					.collect(Collectors.toList());
				course.setTags(tags);
				return course;
			});
	}
}