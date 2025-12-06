package com.wisevra.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompletedLessonDTO {
    private String id;
    private String lessonId;
    private String courseId;
    private String userId;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
