package com.examly.springapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReviewerResponse {
    private Long userId;
    private String fullName;
    private String email;
    private String phoneNumber;
}
