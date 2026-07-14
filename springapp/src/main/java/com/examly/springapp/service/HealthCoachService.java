package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.InvalidExperienceException;
import com.examly.springapp.model.HealthCoach;
import com.examly.springapp.repository.HealthCoachRepo;

@Service
public class HealthCoachService {

    @Autowired
    private HealthCoachRepo healthCoachRepo;

    public HealthCoach addCoach(HealthCoach healthCoach) {

        if (healthCoach.getExperience() < 0) {
            throw new InvalidExperienceException("Experience cannot be negative.");
        }

        return healthCoachRepo.save(healthCoach);
    }

    public List<HealthCoach> getAllCoaches() {
        return healthCoachRepo.findAll();
    }
}
