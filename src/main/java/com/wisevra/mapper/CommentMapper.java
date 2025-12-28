package com.wisevra.mapper;

import com.wisevra.domain.Comment;
import com.wisevra.response.CommentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface CommentMapper {
    @Mapping(target = "user", ignore = true)
    CommentResponse toResponse(Comment comment);
}
