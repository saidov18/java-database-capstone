package com.project.back_end.controllers;

import com.project.back_end.services.TokenService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private final TokenService tokenService;

    public PrescriptionController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    public record PrescriptionRequest(
            @NotNull Long appointmentId,
            @NotBlank String medication,
            @NotBlank String dosage,
            String notes
    ) {}

    @PostMapping
    public ResponseEntity<?> savePrescription(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @Valid @RequestBody PrescriptionRequest request) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Missing or invalid Authorization token"));
        }

        String token = authHeader.substring(7);
        if (!tokenService.validateToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid or expired token"));
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "message", "Prescription saved successfully",
                        "appointmentId", request.appointmentId(),
                        "medication", request.medication(),
                        "dosage", request.dosage()
                ));
    }
}
