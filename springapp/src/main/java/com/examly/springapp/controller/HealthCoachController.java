package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.exception.InvalidExperienceException;
import com.examly.springapp.model.HealthCoach;
import com.examly.springapp.service.HealthCoachService;

@RestController
@CrossOrigin(origins = "http://localhost:8081")
public class HealthCoachController {

    @Autowired
    private HealthCoachService healthCoachService;

    @PostMapping("/addCoach")
    public ResponseEntity<HealthCoach> addCoach(@RequestBody HealthCoach healthCoach) {
        HealthCoach coach = healthCoachService.addCoach(healthCoach);
        return ResponseEntity.status(HttpStatus.CREATED).body(coach);
    }

    @GetMapping("/getAllCoaches")
    public ResponseEntity<List<HealthCoach>> getAllCoaches() {
        return ResponseEntity.ok(healthCoachService.getAllCoaches());
    }

    @ExceptionHandler(InvalidExperienceException.class)
    public ResponseEntity<String> handleInvalidExperienceException(InvalidExperienceException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}