package com.insurance.claims.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimRequestDTO {

    @NotBlank(message = "Policy ID is required")
    private String policyId;

    @NotBlank(message = "Claimant ID is required")
    private String claimantId;

    @NotNull(message = "Incident date is required")
    @PastOrPresent(message = "Incident date cannot be in the future")
    private LocalDate incidentDate;

    @NotNull(message = "Requested claim amount is required")
    @Positive(message = "Claim amount must be greater than zero")
    private BigDecimal requestedAmount;

    @NotBlank(message = "Description of the accident is required")
    @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
    private String description;
}