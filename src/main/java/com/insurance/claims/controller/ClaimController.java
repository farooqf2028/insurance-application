package com.insurance.claims.controller;

import com.insurance.claims.dto.ClaimRequestDTO;
import com.insurance.claims.dto.ClaimResponseDTO;
import com.insurance.claims.entity.Claim;
import com.insurance.claims.repository.ClaimRepository;
import com.insurance.claims.service.ClaimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/claims")
@RequiredArgsConstructor
public class ClaimController {

    private final ClaimService claimService;

    @PostMapping
    public ResponseEntity<ClaimResponseDTO> createClaim(@Valid @RequestBody ClaimRequestDTO claimRequestDTO) {

        ClaimResponseDTO response = claimService.submitClaim(claimRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

//        git commit -m "Developed claims entity,controller,service,Repository Layer"
//git branch -M main
//git remote add origin https://github.com/farooqf2028/insurance-application.git
//git push -u origin main

    }
}
