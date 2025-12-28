package com.wisevra.aggregation;

import com.wisevra.repository.LessonRepository;
import com.wisevra.domain.Module;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;

@Component
@RequiredArgsConstructor
public class LessonAggregation {
    private final LessonRepository lessonRepository;

    public Mono<List<Module>> aggregateLessons(List<Module> modules) {
        return Flux.fromIterable(modules)
            .flatMap(module ->
                lessonRepository.findByModuleId(module.getId())
                    .collectList()
                    .doOnNext(module::setLessons)
                    .thenReturn(module)
            )
            .collectList();
    }

    // Agrega lessons diretamente em um Course e retorna o Course atualizado
    public Mono<com.wisevra.domain.Course> aggregateLessonsOnCourse(com.wisevra.domain.Course course) {
        List<Module> modules = course.getModules();
        if (modules == null || modules.isEmpty()) {
            return Mono.just(course);
        }
        return aggregateLessons(modules)
            .map(modulesWithLessons -> {
                course.setModules(modulesWithLessons);
                return course;
            });
    }

    // Permite uso funcional: .flatMap(lessonAggregation.aggregateLessonsOnCourseFn())
    public java.util.function.Function<com.wisevra.domain.Course, Mono<com.wisevra.domain.Course>> aggregateLessonsOnCourseFn() {
        return this::aggregateLessonsOnCourse;
    }

    
    public java.util.function.Function<List<Module>, Mono<List<Module>>> aggregateLessonsFn() {
        return this::aggregateLessons;
    }
}