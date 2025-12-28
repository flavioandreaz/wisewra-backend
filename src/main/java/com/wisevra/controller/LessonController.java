package com.wisevra.controller;

import com.wisevra.dto.CommentDTO;
import com.wisevra.response.CommentResponse;
import com.wisevra.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/lessons/{lessonId}/comments")
@RequiredArgsConstructor
public class LessonController {
    private final CommentService commentService;

    @GetMapping
    public Flux<CommentResponse> getComments(@PathVariable String lessonId) {
        return commentService.getCommentsByLessonId(lessonId);
    }

    @PostMapping
    public Mono<ResponseEntity<CommentResponse>> createComment(
            @PathVariable String lessonId,
            @RequestBody CommentDTO dto) {
        return commentService.createComment(lessonId, dto)
                .map(ResponseEntity::ok);
    }
}
