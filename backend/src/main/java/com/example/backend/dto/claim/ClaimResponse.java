package com.example.backend.dto.claim;

import com.example.backend.info.ClaimStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClaimResponse {
    private Long id;
    private Long itemId;
    private String itemName;
    private Long claimantId;
    private String proofDescription;
    private ClaimStatus status;
    private LocalDateTime createdAt;
}