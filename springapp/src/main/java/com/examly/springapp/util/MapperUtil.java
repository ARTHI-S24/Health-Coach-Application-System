package com.examly.springapp.util;

import com.examly.springapp.dto.*;
import com.examly.springapp.model.*;

public class MapperUtil {

    private MapperUtil() {
    }

    public static ApplicantResponse toApplicantResponse(Applicant applicant) {
        if (applicant == null) {
            return null;
        }

        User user = applicant.getUser();

        return new ApplicantResponse(
                applicant.getApplicantId(),
                user != null ? user.getFullName() : null,
                user != null ? user.getEmail() : null,
                applicant.getAge(),
                applicant.getGender(),
                applicant.getAddress(),
                applicant.getHealthGoal(),
                applicant.getHeight(),
                applicant.getWeight(),
                applicant.getMedicalHistory()
        );
    }

    public static ApplicationResponse toApplicationResponse(Application application) {
        if (application == null) {
            return null;
        }

        Applicant applicant = application.getApplicant();
        User reviewer = application.getReviewer();

        String applicantName = (applicant != null && applicant.getUser() != null)
                ? applicant.getUser().getFullName()
                : null;

        String reviewerName = (reviewer != null)
                ? reviewer.getFullName()
                : null;

        return new ApplicationResponse(
                application.getApplicationId(),
                applicantName,
                reviewerName,
                application.getHealthConcern(),
                application.getReason(),
                application.getStatus(),
                application.getSubmittedDate(),
                application.getReviewedDate(),
                application.getRemarks()
        );
    }

    public static NotificationResponse toNotificationResponse(Notification notification) {
        if (notification == null) {
            return null;
        }

        return new NotificationResponse(
                notification.getNotificationId(),
                notification.getNotificationType(),
                notification.getMessage(),
                notification.isRead(),
                notification.getCreatedAt()
        );
    }

    public static ReviewerResponse toReviewerResponse(User user) {
        if (user == null) {
            return null;
        }

        return new ReviewerResponse(
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber()
        );
    }

    public static ReportResponse toReportResponse(Report report) {
        if (report == null) {
            return null;
        }

        return new ReportResponse(
                report.getReportId(),
                report.getApplicationId(),
                report.getReportDescription(),
                report.getGeneratedDate()
        );
    }
}