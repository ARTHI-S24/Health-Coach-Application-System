package com.examly.springapp.controller;

import com.examly.springapp.dto.*;
import com.examly.springapp.service.ReviewerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviewers")
@Tag(name = "Reviewers", description = "Endpoints for managing reviewers and reviewing applications")
@CrossOrigin(origins = "*")
public class ReviewerController {

    @Autowired
    private ReviewerService reviewerService;

    @Operation(summary = "Create a reviewer (admin action)")
    @PostMapping
    public ResponseEntity<ApiResponse> createReviewer(@Valid @RequestBody ReviewerRequest request) {
        return ResponseEntity.ok(reviewerService.createReviewer(request));
    }

    @Operation(summary = "Get a reviewer by id")
    @GetMapping("/{id}")
    public ResponseEntity<ReviewerResponse> getReviewerById(@PathVariable Long id) {
        return ResponseEntity.ok(reviewerService.getReviewerById(id));
    }

    @Operation(summary = "Get all reviewers")
    @GetMapping
    public ResponseEntity<List<ReviewerResponse>> getAllReviewers() {
        return ResponseEntity.ok(reviewerService.getAllReviewers());
    }

    @Operation(summary = "Update a reviewer")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateReviewer(@PathVariable Long id,
                                                       @Valid @RequestBody ReviewerRequest request) {
        return ResponseEntity.ok(reviewerService.updateReviewer(id, request));
    }

    @Operation(summary = "Delete a reviewer")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteReviewer(@PathVariable Long id) {
        return ResponseEntity.ok(reviewerService.deleteReviewer(id));
    }

    @Operation(summary = "Review and update the status of an application")
    @PatchMapping("/applications/{applicationId}/status")
    public ResponseEntity<ApplicationResponse> updateApplicationStatus(@PathVariable Long applicationId,
                                                                        @Valid @RequestBody StatusUpdateRequest request,
                                                                        Authentication authentication) {
        return ResponseEntity.ok(
                reviewerService.updateApplicationStatus(applicationId, request, authentication.getName()));
    }
}
