package com.wisevra.aggregation;

import com.wisevra.repository.ModuleRepository;
import com.wisevra.domain.Course;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModuleAggregation {
	private final ModuleRepository moduleRepository;

	public Mono<Course> aggregateModules(Course course) {
		return moduleRepository.findByCourseIdIn(List.of(course.getId()))
			.collectList()
			.map(modules -> {
				course.setModules(new ArrayList<>(modules));
				return course;
			});
	}

    // Permite uso funcional: .flatMap(moduleAggregation.aggregateModulesFn())
    public java.util.function.Function<Course, Mono<Course>> aggregateModulesFn() {
        return this::aggregateModules;
    }
}
