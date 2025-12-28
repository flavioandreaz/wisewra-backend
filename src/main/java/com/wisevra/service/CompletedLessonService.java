package com.wisevra.service;

import com.wisevra.response.CompletedLessonResponse;
import com.wisevra.repository.CompletedLessonRepository;
import com.wisevra.dto.CompletedLessonDTO;
import com.wisevra.mapper.CompletedLessonMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;
 
@Service
@RequiredArgsConstructor
public class CompletedLessonService {
    private final CompletedLessonRepository completedLessonRepository;
    private final CompletedLessonMapper completedLessonMapper;

    
    public Mono<CompletedLessonResponse> createCompletedLesson(String userId, CompletedLessonDTO request) {
        // Implementar lógica de criação
        // Exemplo: converter para entidade, salvar e retornar response
        var entity = completedLessonMapper.toEntity(request);
        entity.setId(UUID.randomUUID().toString());
        entity.setUserId(userId);
        var now = LocalDateTime .now();
        entity.setCreatedAt(now);
        entity.setUpdatedAt(now);
        return completedLessonRepository.insertCompletedLesson(
            entity.getId(),
            entity.getLessonId(),
            entity.getCourseId(),
            entity.getUserId(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        ).then(Mono.just(completedLessonMapper.toResponse(entity)));
    }

    public Mono<CompletedLessonResponse> getCompletedLessonByLessonId(String userId, String lessonId) {
        return completedLessonRepository.findByUserIdAndLessonId(userId, lessonId)
                .map(completedLessonMapper::toResponse);
    }

    public Mono<Void> deleteCompletedLesson(String userId, String completedLessonId) {
        return completedLessonRepository.deleteByUserIdAndId(userId, completedLessonId);
    }

    public Flux<CompletedLessonResponse> getCompletedLessonsByCourse(String userId, String courseId) {
        return completedLessonRepository.findByUserIdAndCourseId(userId, courseId)
                .map(completedLessonMapper::toResponse);
    }
}
