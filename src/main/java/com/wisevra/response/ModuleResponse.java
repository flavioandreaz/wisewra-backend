package com.wisevra.response;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;



@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ModuleResponse implements Serializable {  
    private String id;  
    private String title;
    private String description;
    private String courseId;
    private Integer moduleOrder;
    private LocalDateTime  createdAt;
    private LocalDateTime  updatedAt;
    private List<LessonResponse> lessons;
}