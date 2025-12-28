package com.wisevra.service;

import com.wisevra.repository.CourseRepository;

import com.wisevra.response.CourseResponse;
import com.wisevra.util.CacheNames;
import com.wisevra.domain.Course;

import com.wisevra.mapper.CourseMapper;
import com.wisevra.util.ErrorUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import com.wisevra.enums.CourseStatusEnum;
import com.wisevra.aggregation.ModuleAggregation;
import com.wisevra.aggregation.TagAggregation;
import com.wisevra.cache.ReactiveCacheable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.wisevra.aggregation.LessonAggregation;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final ModuleAggregation moduleAggregation;
    private final TagAggregation tagAggregation;
    private final LessonAggregation lessonAggregation;

    @ReactiveCacheable(cacheName = CacheNames.LONG,  key = "{0}, {1}, {2} , {3} , {4}")
    public Flux<CourseResponse> listCourses(CourseStatusEnum status, List<String> tags, String query, int page, int size) {
        int offset = page * size;
        Flux<Course> courses;
        if (tags != null && !tags.isEmpty()) {
            courses = courseRepository.findCoursesWithTags(status, query, tags, size, offset);
        } else {
            courses = courseRepository.findCoursesWithoutTags(status, query, size, offset);
        }
        return courses
            .flatMap(moduleAggregation.aggregateModulesFn())
            .flatMap(lessonAggregation.aggregateLessonsOnCourseFn())
            .flatMap(tagAggregation.aggregateTagsOnCourseFn())
            .map(courseMapper::toResponse)
            .onErrorMap(ErrorUtils::mapDatabaseError);
    }
   
    @ReactiveCacheable(cacheName = CacheNames.LONG, key = "{0}")
    public Mono<CourseResponse> getCourseBySlug(String slug) {
        return courseRepository.findBySlug(slug)
            .flatMap(moduleAggregation.aggregateModulesFn())
            .flatMap(lessonAggregation.aggregateLessonsOnCourseFn())
            .flatMap(tagAggregation.aggregateTagsOnCourseFn())
            .map(courseMapper::toResponse) 
            .switchIfEmpty(ErrorUtils.notFound("Curso não encontrado"))
            .onErrorMap(ErrorUtils::mapDatabaseError);
    }

    @ReactiveCacheable(cacheName = CacheNames.LONG,  key = "{0}")
    public Mono<CourseResponse> getCourseById(String id) {
        return courseRepository.findById(id)
              .flatMap(moduleAggregation.aggregateModulesFn())
              .flatMap(lessonAggregation.aggregateLessonsOnCourseFn())
              .flatMap(tagAggregation.aggregateTagsOnCourseFn())
              .map(courseMapper::toResponse)
              .switchIfEmpty(ErrorUtils.notFound("Curso não encontrado"))
              .onErrorMap(ErrorUtils::mapDatabaseError);
    }
}
