package com.wisevra.domain;

import lombok.*;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("comment")
public class Comment {
    @Id
    private String id;
    private String lesson_id;
    private String user_id;
    private String content;
    private String parent_id;
    private LocalDateTime  created_at;
    private LocalDateTime  updated_at;
}
