package com.examly.springapp.service;

import com.examly.springapp.dto.ReportResponse;

public interface ReportService {

    ReportResponse getReport(Long id);

    Object getAllReports();

}