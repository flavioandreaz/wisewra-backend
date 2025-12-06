package com.wisevra.response;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String clerkUserId;
    private String imageUrl;
    private String asaasId;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
