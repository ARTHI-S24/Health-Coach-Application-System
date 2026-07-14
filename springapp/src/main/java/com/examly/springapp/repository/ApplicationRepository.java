package com.examly.springapp.repository;

import com.examly.springapp.enums.ApplicationStatus;
import com.examly.springapp.model.Applicant;
import com.examly.springapp.model.Application;
import com.examly.springapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByApplicant(Applicant applicant);

    List<Application> findByReviewer(User reviewer);

    List<Application> findByStatus(ApplicationStatus status);
}
