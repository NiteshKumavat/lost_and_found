package com.example.backend.service;

import com.example.backend.dto.claim.ClaimRequest;
import com.example.backend.dto.claim.ClaimResponse;
import com.example.backend.dto.claim.ClaimStatusUpdate;
import com.example.backend.info.ClaimStatus;
import com.example.backend.model.Claim;
import com.example.backend.model.Item;
import com.example.backend.model.User;
import com.example.backend.repository.ClaimRepository;
import com.example.backend.repository.ItemRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ClaimService {
    private final ClaimRepository claimRepository;
    private final AuthService authService;
    private final ItemRepository itemRepository;

    private ClaimResponse mapToResponse(Claim claim){
        return new ClaimResponse(
                claim.getId(),
                claim.getItem().getId(),
                claim.getItem().getItemName(),
                claim.getClaimant().getId(),
                claim.getProofDescription(),
                claim.getStatus(),
                claim.getCreatedAt()
        );
    }

    public ClaimResponse createClaim(ClaimRequest claimRequest){
        Item item = itemRepository.findById(claimRequest.getItemId())
                .orElseThrow(() -> new RuntimeException("item not found"));

        Long id = authService.getCurrentUser().getId();
        if(item.getUser().getId().equals(id)){
            throw new RuntimeException("You cannot file a claim");
        }
        if(claimRepository.existsByItemIdAndClaimantIdAndStatus(claimRequest.getItemId(), id, ClaimStatus.PENDING)){
            throw new RuntimeException("Claim already exists");
        }

        Claim claim = new Claim();
        claim.setItem(item);
        claim.setProofDescription(claimRequest.getProofDescription());
        claim.setClaimant(authService.getCurrentUser());
        claim.setStatus(ClaimStatus.PENDING);

        Claim savedClaim = claimRepository.save(claim);

        return mapToResponse(savedClaim);
    }

    public ClaimResponse getClaimById(Long id){
        Claim claim = claimRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Claim not found"));

        User user = authService.getCurrentUser();

        boolean isClaimant = claim.getClaimant().getId().equals(user.getId());

        boolean isOwner = claim.getItem().getUser().getId().equals(user.getId());

        if (!isClaimant && !isOwner) {
            throw new RuntimeException("Unauthorized access");
        }
        return mapToResponse(claim);
    }

    public List<ClaimResponse> getMyClaims(){
        Long id = authService.getCurrentUser().getId();
        List<Claim> claims = claimRepository.findByClaimantId(id);

        return claims.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ClaimResponse> getClaimByItem(Long id){
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        User user = authService.getCurrentUser();

        if (!item.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }

        List<Claim> claims = claimRepository.findByItemId(id);

        return claims.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ClaimResponse updateClaimStatus(Long id, ClaimStatusUpdate claimStatusUpdate){
        Claim claim = claimRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Claim Not found"));

        User user = authService.getCurrentUser();

        if (!claim.getItem().getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Only item owner can update claim");
        }

        if (claim.getStatus() != ClaimStatus.PENDING) {
            throw new RuntimeException("Claim already processed");
        }

        if(claimStatusUpdate.getClaimStatus() != ClaimStatus.APPROVED &&
        claimStatusUpdate.getClaimStatus() != ClaimStatus.REJECTED){
            throw new RuntimeException("Invalid claim status");
        }

        claim.setStatus(claimStatusUpdate.getClaimStatus());

        Claim savedClaim = claimRepository.save(claim);

        return mapToResponse(savedClaim);
    }

    public void deleteClaim(Long id){
        Claim claim = claimRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Claim Not found"));

        if(!claim.getClaimant().getId().equals(authService.getCurrentUser().getId())){
            throw new RuntimeException("Claim does not belong to you");
        }

        claimRepository.delete(claim);

    }
}
