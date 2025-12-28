package com.wisevra.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompletedLessonDTO {
    private String id;
    private String lessonId;
    private String courseId;
    private String userId;
    private LocalDateTime  createdAt;
    private LocalDateTime  updatedAt;
}
