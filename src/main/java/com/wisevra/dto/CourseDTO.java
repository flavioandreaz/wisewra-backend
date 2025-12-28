package com.wisevra.dto;

import com.wisevra.enums.CourseStatusEnum;
import com.wisevra.enums.CourseDifficultyEnum;
import com.wisevra.domain.Tag;
import com.wisevra.domain.Module;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

import java.util.List;

import org.springframework.data.annotation.Transient;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTO {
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
    private LocalDateTime  createdAt;
    private LocalDateTime  updatedAt;
    private List<Tag> tags;
    private List<Module> modules;
    @Transient
    private List<CompletedLessonDTO> completedLessons;
}