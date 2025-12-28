package com.wisevra.controller;

import com.wisevra.service.UserService;
import com.wisevra.response.UserResponse;
import com.wisevra.dto.UserDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/{userId}")
    public Mono<UserResponse> getUserById(@PathVariable String userId) {
        return userService.getUserById(userId);
    }

    @GetMapping("/provider/{providerUserId}")
    public Mono<UserResponse> getUserByproviderUserId(@PathVariable String providerUserId) {
        return userService.getUserByproviderUserId(providerUserId);
    }

    @PatchMapping("/{userId}")
    public Mono<UserResponse> updateUser(@PathVariable String userId, @RequestBody UserDTO userDTO) {
        return userService.updateUserFields(userId, userDTO);
    }
 
}


