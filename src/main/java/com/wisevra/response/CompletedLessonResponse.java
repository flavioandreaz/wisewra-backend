package com.wisevra.response;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompletedLessonResponse implements Serializable{
    private String id;
    private String lessonId;
    private String courseId;
    private String userId;
    private LocalDateTime  createdAt;
    private LocalDateTime  updatedAt;
}
