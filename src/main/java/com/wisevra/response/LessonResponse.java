package com.wisevra.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LessonResponse implements Serializable {
    private String id;
    private String title;
    private String description;
    private String videoId;
    private Integer durationInMs;
    private Integer lessonOrder;
    private String moduleId;
    private LocalDateTime  createdAt;
    private LocalDateTime  updatedAt;
    private List<CompletedLessonResponse> completedLessons;
}