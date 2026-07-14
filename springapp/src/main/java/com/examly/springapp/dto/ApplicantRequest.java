package com.examly.springapp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ApplicantRequest {

    @NotBlank(message = "Age is required")
    private String age;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Health goal is required")
    private String healthGoal;

    private Double height;

    private Double weight;

    private String medicalHistory;
}
