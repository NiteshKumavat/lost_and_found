package com.example.backend.repository;

import com.example.backend.info.ClaimStatus;
import com.example.backend.model.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
    List<Claim> findByItemId(Long itemId);
    List<Claim> findByClaimantId(Long claimantId);
    boolean existsByItemIdAndClaimantIdAndStatus(
            Long itemId,
            Long claimantId,
            ClaimStatus status
    );

    List<Claim> findByStatus(ClaimStatus status);
    List<Claim> findByItemIdAndStatus(Long itemId, ClaimStatus status);
    List<Claim> findByClaimantIdAndStatus(Long claimantId, ClaimStatus status);
}
