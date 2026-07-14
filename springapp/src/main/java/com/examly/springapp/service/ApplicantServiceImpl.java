package com.examly.springapp.service;

import com.examly.springapp.dto.ApiResponse;
import com.examly.springapp.dto.ApplicantRequest;
import com.examly.springapp.dto.ApplicantResponse;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Applicant;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ApplicantRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.util.MapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicantServiceImpl implements ApplicantService {

    @Autowired
    private ApplicantRepository applicantRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public ApiResponse createApplicant(String email, ApplicantRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Applicant applicant = Applicant.builder()
                .user(user)
                .age(request.getAge())
                .gender(request.getGender())
                .address(request.getAddress())
                .healthGoal(request.getHealthGoal())
                .height(request.getHeight())
                .weight(request.getWeight())
                .medicalHistory(request.getMedicalHistory())
                .build();
        applicantRepository.save(applicant);
        return new ApiResponse(true, "Applicant profile created successfully");
    }

    @Override
    public ApplicantResponse getApplicantById(Long id) {
        Applicant applicant = applicantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Applicant not found"));
        return MapperUtil.toApplicantResponse(applicant);
    }

    @Override
    public List<ApplicantResponse> getAllApplicants() {
        return applicantRepository.findAll().stream()
                .map(MapperUtil::toApplicantResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ApiResponse updateApplicant(Long id, ApplicantRequest request) {
        Applicant applicant = applicantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Applicant not found"));
        applicant.setAge(request.getAge());
        applicant.setGender(request.getGender());
        applicant.setAddress(request.getAddress());
        applicant.setHealthGoal(request.getHealthGoal());
        applicant.setHeight(request.getHeight());
        applicant.setWeight(request.getWeight());
        applicant.setMedicalHistory(request.getMedicalHistory());
        applicantRepository.save(applicant);
        return new ApiResponse(true, "Applicant profile updated successfully");
    }

    @Override
    public ApiResponse deleteApplicant(Long id) {
        if (!applicantRepository.existsById(id))
            throw new ResourceNotFoundException("Applicant not found");
        applicantRepository.deleteById(id);
        return new ApiResponse(true, "Applicant profile deleted successfully");
    }
}
