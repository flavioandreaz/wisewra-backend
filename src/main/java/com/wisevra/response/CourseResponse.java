package com.wisevra.response;

import com.wisevra.enums.CourseStatusEnum;
import com.wisevra.enums.CourseDifficultyEnum;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponse implements Serializable{
    private String id;
    private CourseStatusEnum status;
    private String title;
    private String slug;
    private String description;
    private String shortDescription;
    private String thumbnail;
    private Double price;
    private Double discountPrice;
    private CourseDifficultyEnum difficulty;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
        private List<TagResponse> tags;
        private List<ModuleResponse> modules;
        // Added completedLessons field
        private List<CompletedLessonResponse> completedLessons;
}