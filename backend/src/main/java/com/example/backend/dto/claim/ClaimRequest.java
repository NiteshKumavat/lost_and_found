package com.example.backend.dto.claim;


import lombok.Data;

@Data
public class ClaimRequest {
    private Long itemId;
    private String proofDescription;
}