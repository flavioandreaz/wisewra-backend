package com.wisevra.controller;

import com.wisevra.service.UserService;
import com.wisevra.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/users")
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
 
}


