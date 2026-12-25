package com.example.backend.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class RegisterRequest {
    private String email;
    private String UserName;
    private String password;
}
