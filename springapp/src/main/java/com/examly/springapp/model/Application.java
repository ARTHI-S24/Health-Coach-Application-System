package com.examly.springapp.model;

import com.examly.springapp.enums.ApplicationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long applicationId;

    @ManyToOne
    @JoinColumn(name = "applicant_id", nullable = false)
    private Applicant applicant;

    @ManyToOne
    @JoinColumn(name = "reviewer_id")
    private User reviewer;

    @NotBlank(message = "Health concern is required")
    private String healthConcern;

    @NotBlank(message = "Reason for applying is required")
    private String reason;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ApplicationStatus status = ApplicationStatus.PENDING;

    private LocalDate submittedDate;

    private LocalDate reviewedDate;

    @Column(length = 1000)
    private String remarks;

}
