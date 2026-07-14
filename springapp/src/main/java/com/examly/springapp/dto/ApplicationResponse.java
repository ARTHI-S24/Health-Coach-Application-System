package com.examly.springapp.dto;

import com.examly.springapp.enums.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationResponse {
    private Long applicationId;
    private String applicantName;
    private String reviewerName;
    private String healthConcern;
    private String reason;
    private ApplicationStatus status;
    private LocalDate submittedDate;
    private LocalDate reviewedDate;
    private String remarks;
}
