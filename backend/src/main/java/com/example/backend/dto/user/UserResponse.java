package com.example.backend.dto.user;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private Long id;
    private String UserName;
    private String email;
    private LocalDateTime createdAt;
}
