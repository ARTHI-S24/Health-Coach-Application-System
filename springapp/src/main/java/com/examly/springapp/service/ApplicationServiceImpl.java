package com.examly.springapp.service;

import com.examly.springapp.dto.ApplicationRequest;
import com.examly.springapp.dto.ApplicationResponse;
import com.examly.springapp.dto.StatusUpdateRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Applicant;
import com.examly.springapp.model.Application;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ApplicantRepository;
import com.examly.springapp.repository.ApplicationRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.util.MapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private ApplicantRepository applicantRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<ApplicationResponse> getAllApplications() {
        return applicationRepository.findAll().stream()
                .map(MapperUtil::toApplicationResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ApplicationResponse getApplicationById(Long id) {
        Application app = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        return MapperUtil.toApplicationResponse(app);
    }

    @Override
    public ApplicationResponse submitApplication(String applicantEmail, ApplicationRequest request) {
        User user = userRepository.findByEmail(applicantEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Applicant applicant = applicantRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Applicant profile not found"));
        Application app = Application.builder()
                .applicant(applicant)
                .healthConcern(request.getHealthConcern())
                .reason(request.getReason())
                .submittedDate(LocalDate.now())
                .build();
        return MapperUtil.toApplicationResponse(applicationRepository.save(app));
    }

    @Override
    public ApplicationResponse updateApplication(Long id, ApplicationRequest request) {
        Application app = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        app.setHealthConcern(request.getHealthConcern());
        app.setReason(request.getReason());
        return MapperUtil.toApplicationResponse(applicationRepository.save(app));
    }

    @Override
    public ApplicationResponse updateStatus(Long applicationId, StatusUpdateRequest request, String reviewerEmail) {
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

    @Override
    public void deleteApplication(Long id) {
        if (!applicationRepository.existsById(id))
            throw new ResourceNotFoundException("Application not found");
        applicationRepository.deleteById(id);
    }
}
