package com.wisevra.mapper;

import com.wisevra.domain.CompletedLesson;
import com.wisevra.dto.CompletedLessonDTO;
import com.wisevra.response.CompletedLessonResponse;
import org.mapstruct.Mapper;

@Mapper
public interface CompletedLessonMapper {
    
    CompletedLessonDTO toDTO(CompletedLesson entity);
    CompletedLessonResponse toResponse(CompletedLesson entity);
    CompletedLesson toEntity(CompletedLessonDTO dto);
}
