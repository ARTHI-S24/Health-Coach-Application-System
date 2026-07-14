package com.examly.springapp.service;

import com.examly.springapp.dto.*;

import java.util.List;

public interface ApplicationService {

    List<ApplicationResponse> getAllApplications();

    ApplicationResponse getApplicationById(Long id);

    ApplicationResponse submitApplication(String applicantEmail, ApplicationRequest request);

    ApplicationResponse updateApplication(Long id, ApplicationRequest request);

    ApplicationResponse updateStatus(Long applicationId, StatusUpdateRequest request, String reviewerEmail);

    void deleteApplication(Long id);
}
