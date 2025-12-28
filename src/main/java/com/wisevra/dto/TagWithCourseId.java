package com.wisevra.dto;

import com.wisevra.domain.Tag;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TagWithCourseId {
    private String courseId;
    private Tag tag;
}
