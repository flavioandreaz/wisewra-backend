package com.wisevra.mapper;

import org.mapstruct.Mapper;


import com.wisevra.domain.User;

import com.wisevra.response.UserResponse;

@Mapper
public interface UserMapper {
    UserResponse toResponse(User user);
} 
 