package com.examly.springapp.controller;

import com.examly.springapp.dto.ReportResponse;
import com.examly.springapp.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@Tag(name = "Reports", description = "Endpoints for retrieving generated reports")
@CrossOrigin(origins = "*")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @Operation(summary = "Get a report by id")
    @GetMapping("/{id}")
    public ResponseEntity<ReportResponse> getReport(@PathVariable Long id) {
        return ResponseEntity.ok(reportService.getReport(id));
    }

    @Operation(summary = "Get all reports")
    @GetMapping
    public ResponseEntity<Object> getAllReports() {
        return ResponseEntity.ok(reportService.getAllReports());
    }
}
