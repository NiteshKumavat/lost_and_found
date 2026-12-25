package com.example.backend.controller;


import com.example.backend.dto.claim.ClaimRequest;
import com.example.backend.dto.claim.ClaimResponse;
import com.example.backend.dto.claim.ClaimStatusUpdate;
import com.example.backend.service.ClaimService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claim")
@RequiredArgsConstructor
public class ClaimController {

    private ClaimService claimService;

    @PostMapping
    public ResponseEntity<ClaimResponse> createClaim(
            @RequestBody ClaimRequest claimRequest) {

        ClaimResponse response = claimService.createClaim(claimRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get Claim By ID
    @GetMapping("/{id}")
    public ResponseEntity<ClaimResponse> getClaimById(
            @PathVariable Long id) {

        return ResponseEntity.ok(claimService.getClaimById(id));
    }

    // Get My Claims (Claims filed by logged-in user)
    @GetMapping("/my-claims")
    public ResponseEntity<List<ClaimResponse>> getMyClaims() {

        return ResponseEntity.ok(claimService.getMyClaims());
    }

    // Get Claims For An Item (Only item owner)
    @GetMapping("/item/{id}")
    public ResponseEntity<List<ClaimResponse>> getClaimByItem(
            @PathVariable Long id) {

        return ResponseEntity.ok(claimService.getClaimByItem(id));
    }

    // Approve or Reject Claim
    @PatchMapping("/{id}/status")
    public ResponseEntity<ClaimResponse> updateClaimStatus(
            @PathVariable Long id,
            @RequestBody ClaimStatusUpdate claimStatusUpdate) {

        return ResponseEntity.ok(
                claimService.updateClaimStatus(id, claimStatusUpdate)
        );
    }

    // Delete Claim
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClaim(
            @PathVariable Long id) {

        claimService.deleteClaim(id);

        return ResponseEntity.noContent().build();
    }

}
