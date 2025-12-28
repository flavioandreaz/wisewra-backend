package com.wisevra.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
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
