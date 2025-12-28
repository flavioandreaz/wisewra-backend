package com.wisevra.domain;

import lombok.*;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.annotation.Transient;

import java.time.LocalDateTime;
import java.util.List;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("lesson")
public class Lesson {
    private String id;
    private String title;
    private String description;
    private String videoId;
    private Integer durationInMs;
    private Integer lessonOrder;
    private String moduleId;
    private LocalDateTime  createdAt;
    private LocalDateTime  updatedAt;

    @Transient
    private List<CompletedLesson> completedLessons;

}
