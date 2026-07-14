package com.examly.springapp.service;

import com.examly.springapp.dto.*;
import com.examly.springapp.enums.ApplicationStatus;
import com.examly.springapp.enums.RoleType;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Application;
import com.examly.springapp.model.Report;
import com.examly.springapp.repository.ApplicantRepository;
import com.examly.springapp.repository.ApplicationRepository;
import com.examly.springapp.repository.ReportRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.util.MapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private ApplicantRepository applicantRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ReportRepository reportRepository;

    @Override
    public DashboardResponse getDashboard() {
        long totalApplicants = applicantRepository.count();
        long totalApplications = applicationRepository.count();
        long approved = applicationRepository.findByStatus(ApplicationStatus.APPROVED).size();
        long rejected = applicationRepository.findByStatus(ApplicationStatus.REJECTED).size();
        long pending = applicationRepository.findByStatus(ApplicationStatus.PENDING).size();
        return new DashboardResponse(totalApplicants, totalApplications, approved, rejected, pending);
    }

    @Override
    public List<ApplicantResponse> getApplicants() {
        return applicantRepository.findAll().stream()
                .map(MapperUtil::toApplicantResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReviewerResponse> getReviewers() {
        return userRepository.findByRole(RoleType.REVIEWER).stream()
                .map(MapperUtil::toReviewerResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ReportResponse generateReport(Long applicationId) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        Report report = Report.builder()
                .applicationId(applicationId)
                .reportDescription("Report for application " + applicationId + " - Status: " + app.getStatus())
                .generatedDate(LocalDate.now())
                .build();
        return MapperUtil.toReportResponse(reportRepository.save(report));
    }
}
