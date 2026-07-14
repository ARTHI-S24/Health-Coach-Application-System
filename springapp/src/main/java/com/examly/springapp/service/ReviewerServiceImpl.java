package com.examly.springapp.service;

import com.examly.springapp.dto.*;
import com.examly.springapp.enums.RoleType;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Application;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ApplicationRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.util.MapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewerServiceImpl implements ReviewerService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse createReviewer(ReviewerRequest request) {
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(RoleType.REVIEWER)
                .phoneNumber(request.getPhoneNumber())
                .build();
        userRepository.save(user);
        return new ApiResponse(true, "Reviewer created successfully");
    }

    @Override
    public ReviewerResponse getReviewerById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reviewer not found"));
        return MapperUtil.toReviewerResponse(user);
    }

    @Override
    public List<ReviewerResponse> getAllReviewers() {
        return userRepository.findByRole(RoleType.REVIEWER).stream()
                .map(MapperUtil::toReviewerResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ApiResponse updateReviewer(Long id, ReviewerRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reviewer not found"));
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        if (request.getPassword() != null && !request.getPassword().isBlank())
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
        return new ApiResponse(true, "Reviewer updated successfully");
    }

    @Override
    public ApiResponse deleteReviewer(Long id) {
        if (!userRepository.existsById(id))
            throw new ResourceNotFoundException("Reviewer not found");
        userRepository.deleteById(id);
        return new ApiResponse(true, "Reviewer deleted successfully");
    }

    @Override
    public ApplicationResponse updateApplicationStatus(Long applicationId, StatusUpdateRequest request, String reviewerEmail) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        User reviewer = userRepository.findByEmail(reviewerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Reviewer not found"));
        app.setStatus(request.getStatus());
        app.setRemarks(request.getRemarks());
        app.setReviewer(reviewer);
        app.setReviewedDate(LocalDate.now());
        return MapperUtil.toApplicationResponse(applicationRepository.save(app));
    }
}
