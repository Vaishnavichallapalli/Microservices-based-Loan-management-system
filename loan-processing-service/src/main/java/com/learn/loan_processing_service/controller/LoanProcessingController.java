package com.learn.loan_processing_service.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.loan_processing_service.dto.LoanRequestDTO;
import com.learn.loan_processing_service.dto.ProcessingResponseDTO;
import com.learn.loan_processing_service.service.LoanProcessingServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/processing")
@RequiredArgsConstructor
public class LoanProcessingController {

    private final LoanProcessingServiceImpl service;

    @PostMapping("/evaluate")
    public ResponseEntity<?>  evaluateLoan( @RequestHeader("X-ROLE") String role, @Valid @RequestBody LoanRequestDTO request) {
    	return ResponseEntity.status(HttpStatus.OK).body(service.processLoan( request,role));
    	
    }
  
    
}