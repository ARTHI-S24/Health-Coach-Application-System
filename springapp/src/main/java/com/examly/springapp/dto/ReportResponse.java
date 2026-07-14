package com.examly.springapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportResponse {
    private Long reportId;
    private Long applicationId;
    private String reportDescription;
    private LocalDate generatedDate;
}
