package com.examly.springapp.controller;

import com.examly.springapp.dto.*;
import com.examly.springapp.service.ApplicantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applicants")
@Tag(name = "Applicants", description = "Endpoints for managing applicant profiles")
@CrossOrigin(origins = "*")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;

    @Operation(summary = "Create the applicant profile for the logged-in user")
    @PostMapping
    public ResponseEntity<ApiResponse> createApplicant(@Valid @RequestBody ApplicantRequest request,
                                                        Authentication authentication) {
        return ResponseEntity.ok(applicantService.createApplicant(authentication.getName(), request));
    }

    @Operation(summary = "Get an applicant profile by id")
    @GetMapping("/{id}")
    public ResponseEntity<ApplicantResponse> getApplicantById(@PathVariable Long id) {
        return ResponseEntity.ok(applicantService.getApplicantById(id));
    }

    @Operation(summary = "Get all applicant profiles")
    @GetMapping
    public ResponseEntity<List<ApplicantResponse>> getAllApplicants() {
        return ResponseEntity.ok(applicantService.getAllApplicants());
    }

    @Operation(summary = "Update an applicant profile")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateApplicant(@PathVariable Long id,
                                                        @Valid @RequestBody ApplicantRequest request) {
        return ResponseEntity.ok(applicantService.updateApplicant(id, request));
    }

    @Operation(summary = "Delete an applicant profile")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteApplicant(@PathVariable Long id) {
        return ResponseEntity.ok(applicantService.deleteApplicant(id));
    }
}
