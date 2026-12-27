package com.project.back_end.services;

import com.project.back_end.models.Doctor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class DoctorService {

    private final List<Doctor> doctors = new ArrayList<>();
    private final TokenService tokenService;

    public DoctorService(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    public List<Doctor> getAllDoctors() {
        return doctors;
    }

    public List<String> getAvailableTimeSlots(Long doctorId, LocalDate date) {
        return doctors.stream()
                .filter(d -> doctorId.equals(d.getId()))
                .findFirst()
                .map(d -> d.getAvailableTimes() != null
                        ? new ArrayList<>(d.getAvailableTimes())
                        : List.<String>of())
                .orElseGet(() -> List.of("09:00", "10:00", "11:00", "14:00", "15:00"));
    }

    public ResponseEntity<?> validateLogin(String email, String password) {
        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Email and password are required"));
        }

        Optional<Doctor> doctorOpt = doctors.stream()
                .filter(d -> email.equalsIgnoreCase(d.getEmail()) && password.equals(d.getPassword()))
                .findFirst();

        if (doctorOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid doctor credentials"));
        }

        String token = tokenService.generateToken(email);
        return ResponseEntity.ok(Map.of(
                "message", "Login successful",
                "token", token,
                "doctorId", doctorOpt.get().getId()
        ));
    }
}
