package com.wisevra.controller;

import com.wisevra.response.CourseResponse;
import com.wisevra.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import java.util.UUID;
import java.util.Objects;
import jakarta.validation.constraints.NotBlank;
import com.wisevra.enums.CourseStatusEnum;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;


import org.springframework.validation.annotation.Validated;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

  

    @GetMapping
    public Mono<ResponseEntity<List<CourseResponse>>> listCourses(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(required = false) CourseStatusEnum status,
        @RequestParam(required = false) List<String> tags,
        @RequestParam(required = false) String query
    ) {
        return courseService.listCourses(status, tags, query, page, size)
            .collectList()
            .map(list -> {
                String requestId = UUID.randomUUID().toString();
                String eTag = Integer.toHexString(Objects.hashCode(list));
                log.debug("Retornando {} cursos | X-Request-Id: {} | page: {} | size: {}", list.size(), requestId, page, size);
                return ResponseEntity.ok()
                    .header("X-Total-Count", String.valueOf(list.size()))
                    .header("X-Request-Id", requestId)
                    .header("X-Page", String.valueOf(page))
                    .header("X-Per-Page", String.valueOf(size))
                    .header(HttpHeaders.CACHE_CONTROL, "public, max-age=60")
                    .header(HttpHeaders.ETAG, eTag)
                    .body(list);
            });
    }

    @GetMapping("/{slug}")
    public Mono<ResponseEntity<CourseResponse>> getCourseBySlug(@PathVariable @NotBlank String slug) {
        return courseService.getCourseBySlug(slug)
            .map(course -> {
                String requestId = UUID.randomUUID().toString();
                String eTag = Integer.toHexString(Objects.hashCode(course));
                log.debug("Retornando: {} | X-Request-Id: {} | ETag: {}", course, requestId, eTag);
                return ResponseEntity.ok()
                    .header("X-Request-Id", requestId)
                    .header(HttpHeaders.CACHE_CONTROL, "public, max-age=60")
                    .header(HttpHeaders.ETAG, eTag)
                    .body(course);
            })
            .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/id/{id}")
    public Mono<ResponseEntity<CourseResponse>> getCourseById(@PathVariable @NotBlank String id) {
        return courseService.getCourseById(id)
            .map(course -> {
                String requestId = UUID.randomUUID().toString();
                String eTag = Integer.toHexString(Objects.hashCode(course));
                log.debug("Retornando: {} | X-Request-Id: {} | ETag: {}", course, requestId, eTag);
                return ResponseEntity.ok()
                    .header("X-Request-Id", requestId)
                    .header(HttpHeaders.CACHE_CONTROL, "public, max-age=60")
                    .header(HttpHeaders.ETAG, eTag)
                    .body(course);
            })
            .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
