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
public class ModuleDTO {
    private String id;
    private String title;
    private String description;
    private String courseId;
    private Integer moduleOrder;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private List<LessonDTO> lessons;
}
