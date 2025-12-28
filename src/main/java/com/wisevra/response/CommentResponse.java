package com.wisevra.response;

import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentResponse implements Serializable{
    private String id;
    private String lesson_id;
    private String content;
    private String parent_id;
    private LocalDateTime  created_at;
    private LocalDateTime  updated_at;
    private UserResponse user;

}
