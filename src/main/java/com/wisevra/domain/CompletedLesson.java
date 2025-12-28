package com.wisevra.domain;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("completed_lessons")
public class CompletedLesson {
    @Id
    private String id;
    private String lessonId;
    private String courseId;
    private String userId;
    private LocalDateTime  createdAt;
    private LocalDateTime  updatedAt;
}
