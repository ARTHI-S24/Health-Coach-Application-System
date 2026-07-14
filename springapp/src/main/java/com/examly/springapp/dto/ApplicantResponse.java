package com.examly.springapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicantResponse {
    private Long applicantId;
    private String fullName;
    private String email;
    private String age;
    private String gender;
    private String address;
    private String healthGoal;
    private Double height;
    private Double weight;
    private String medicalHistory;
}
