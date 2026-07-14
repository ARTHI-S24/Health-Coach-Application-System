package com.examly.springapp.service;

import com.examly.springapp.dto.*;

import java.util.List;

public interface ApplicantService {

    ApiResponse createApplicant(String email, ApplicantRequest request);

    ApplicantResponse getApplicantById(Long id);

    List<ApplicantResponse> getAllApplicants();

    ApiResponse updateApplicant(Long id, ApplicantRequest request);

    ApiResponse deleteApplicant(Long id);
}
