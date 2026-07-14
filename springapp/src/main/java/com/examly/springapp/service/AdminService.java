package com.examly.springapp.service;

import com.examly.springapp.dto.*;

import java.util.List;

public interface AdminService {

    DashboardResponse getDashboard();

    List<ApplicantResponse> getApplicants();

    List<ReviewerResponse> getReviewers();

    ReportResponse generateReport(Long applicationId);
}
