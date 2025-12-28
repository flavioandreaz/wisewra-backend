package com.wisevra.response;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse implements Serializable{
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String clerkUserId;
    private String imageUrl;
    private String asaasId;
    private LocalDateTime  createdAt;
    private LocalDateTime  updatedAt;
}
