package com.wisevra.dto;

import java.time.LocalDateTime;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {
    private String id;
    private String lessonId;
    private String userId;
    private String content;
    private String parentId;
    private LocalDateTime  createdAt;
    private LocalDateTime  updatedAt;
    private String courseSlug;
}
