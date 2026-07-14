package com.examly.springapp.service;

import com.examly.springapp.dto.ReportResponse;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Report;
import com.examly.springapp.repository.ReportRepository;
import com.examly.springapp.util.MapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private ReportRepository reportRepository;

    @Override
    public ReportResponse getReport(Long id) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report not found"));
        return MapperUtil.toReportResponse(report);
    }

    @Override
    public Object getAllReports() {
        return reportRepository.findAll().stream()
                .map(MapperUtil::toReportResponse)
                .collect(Collectors.toList());
    }
}
