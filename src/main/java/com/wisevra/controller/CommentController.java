package com.wisevra.controller;

import com.wisevra.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/comments")
@RequiredArgsConstructor
public class CommentController {
	private final CommentService commentService;

	@DeleteMapping("/{commentId}")
	public Mono<ResponseEntity<Void>> deleteComment(@PathVariable String commentId) {
		return commentService.deleteComment(commentId)
			.thenReturn(ResponseEntity.noContent().build());
	}
}
