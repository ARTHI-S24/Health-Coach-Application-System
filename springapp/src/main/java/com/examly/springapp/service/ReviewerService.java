package com.examly.springapp.service;

import com.examly.springapp.dto.*;

import java.util.List;

public interface ReviewerService {

    ApiResponse createReviewer(ReviewerRequest request);

    ReviewerResponse getReviewerById(Long id);

    List<ReviewerResponse> getAllReviewers();

    ApiResponse updateReviewer(Long id, ReviewerRequest request);

    ApiResponse deleteReviewer(Long id);

    ApplicationResponse updateApplicationStatus(Long applicationId, StatusUpdateRequest request, String reviewerEmail);
}
