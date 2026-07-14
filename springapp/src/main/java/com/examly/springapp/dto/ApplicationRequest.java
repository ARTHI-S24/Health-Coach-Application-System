package com.examly.springapp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ApplicationRequest {

    @NotBlank(message = "Health concern is required")
    private String healthConcern;

    @NotBlank(message = "Reason is required")
    private String reason;
}
