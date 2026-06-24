package com.insurance.claims.dto;

import com.insurance.claims.entity.ClaimStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimResponseDTO {
    private String claimNumber;      // Expose public business key, NOT the database Long id
    private String policyId;
    private String claimantId;
    private LocalDate incidentDate;
    private BigDecimal requestedAmount;
    private ClaimStatus status;
    private String description;
    private LocalDateTime createdAt;
}