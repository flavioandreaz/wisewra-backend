package com.wisevra.service;

import com.wisevra.domain.Comment;
import com.wisevra.dto.CommentDTO;
import com.wisevra.mapper.CommentMapper;
import com.wisevra.mapper.UserMapper;
import com.wisevra.repository.UserRepository;
import com.wisevra.response.UserResponse;
import com.wisevra.repository.CommentRepository;
import com.wisevra.response.CommentResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.wisevra.util.CacheNames;

import java.time.LocalDateTime;

import java.util.UUID;

@SuppressWarnings("null")
@Service
@RequiredArgsConstructor
public class CommentService {

    private final ApplicationEventPublisher eventPublisher;
  
    private final CommentRepository commentRepository;
    private final CommentMapper commentMapper;
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Cacheable(value = CacheNames.SHORT, key = "#lesson_id")
    public Flux<CommentResponse> getCommentsByLessonId(String lesson_id) {
        return commentRepository.findByLessonId(lesson_id)
            .flatMap(comment ->
                userRepository.findById(comment.getUser_id())
                    .map(user -> {
                        UserResponse userResponse = userMapper.toResponse(user);
                        CommentResponse response = commentMapper.toResponse(comment);
                        response.setUser(userResponse);
                        return response;
                    })
            );
    }

    public Mono<CommentResponse> createComment(String lesson_id, CommentDTO dto) {
        Comment comment = Comment.builder()
            .id(UUID.randomUUID().toString())
            .lesson_id(lesson_id)
            .user_id(dto.getUserId())
            .content(dto.getContent())
            .parent_id(dto.getParentId())
            .created_at(LocalDateTime.now())
            .updated_at(LocalDateTime.now())
            .build();
        return commentRepository.save(comment)
            .flatMap(savedComment ->
                userRepository.findById(savedComment.getUser_id())
                    .map(user -> {
                        UserResponse userResponse = userMapper.toResponse(user);
                        CommentResponse response = commentMapper.toResponse(savedComment);
                        response.setUser(userResponse);
                        //eventPublisher.publishEvent(new CacheEvictEvent(this, CacheNames.SHORT, lesson_id));
                        return response;
                    })
            );
    }


    public Mono<Void> deleteComment(String commentId) {
        return commentRepository.findById(commentId)
            .flatMap(comment -> {
                //eventPublisher.publishEvent(new CacheEvictEvent(this, CacheNames.SHORT, comment.getLesson_id()));
                return commentRepository.deleteById(commentId);
            });
    }
}
