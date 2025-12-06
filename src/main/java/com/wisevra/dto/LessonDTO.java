package com.wisevra.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.OffsetDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LessonDTO {
    private String id;
    private String title;
    private String description;
    private String videoId;
    private Integer durationInMs;
    private Integer lessonOrder;
    private String moduleId;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private List<CompletedLessonDTO> completedLessons;
}
