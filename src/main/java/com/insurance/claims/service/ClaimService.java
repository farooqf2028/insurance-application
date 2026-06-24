package com.insurance.claims.service;

import com.insurance.claims.dto.ClaimRequestDTO;
import com.insurance.claims.dto.ClaimResponseDTO;
import com.insurance.claims.entity.Claim;
import com.insurance.claims.entity.ClaimStatus;
import com.insurance.claims.repository.ClaimRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClaimService {

    private final ClaimRepository claimRepository;

    @Transactional
    public ClaimResponseDTO submitClaim(ClaimRequestDTO requestDTO) {

        String generatedClaimNumber = "CLM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Claim claim = Claim.builder()
                .claimNumber(generatedClaimNumber)
                .policyId(requestDTO.getPolicyId())
                .claimantId(requestDTO.getClaimantId())
                .incidentDate(requestDTO.getIncidentDate())
                .requestedAmount(requestDTO.getRequestedAmount())
                .description(requestDTO.getDescription())
                .status(ClaimStatus.FILED)
                .build();


        Claim savedClaim = claimRepository.save(claim);

        // Map the saved Entity directly to our clean Response DTO
        return ClaimResponseDTO.builder()
                .claimNumber(savedClaim.getClaimNumber())
                .policyId(savedClaim.getPolicyId())
                .claimantId(savedClaim.getClaimantId())
                .incidentDate(savedClaim.getIncidentDate())
                .requestedAmount(savedClaim.getRequestedAmount())
                .status(savedClaim.getStatus())
                .description(savedClaim.getDescription())
                .createdAt(savedClaim.getCreatedAt())
                .build();
    }
}
