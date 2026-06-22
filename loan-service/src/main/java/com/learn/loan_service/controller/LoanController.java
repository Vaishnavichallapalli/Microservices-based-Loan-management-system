package com.learn.loan_service.controller;



import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.loan_service.dto.LoanRequest;
import com.learn.loan_service.dto.LoanResponse;
import com.learn.loan_service.dto.StatusUpdateRequest;
import com.learn.loan_service.service.LoanServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanServiceImpl service;

    @PostMapping
    public ResponseEntity<?> createLoan(@Valid @RequestBody LoanRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(service.submitLoan(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoan( @PathVariable Long id) {

        return ResponseEntity.status(HttpStatus.OK).body(service.getLoan(id));
        
    }

    @GetMapping
    public ResponseEntity<?> getAllLoans() {

    	 return ResponseEntity.status(HttpStatus.OK).body(service.getAllLoans());
       
    }

    
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(
            @RequestHeader("X-ROLE") String role,
            @PathVariable Long id,
            @RequestBody StatusUpdateRequest request) {

        
    	 return ResponseEntity.status(HttpStatus.OK).body(service.updateStatus( id,request,role));
      
    }
    
    @PutMapping("/{id}/status-update")
    public ResponseEntity<LoanResponse> internalStatusUpdate(
            @PathVariable Long id,
            @RequestBody StatusUpdateRequest request) {
   	 return ResponseEntity.status(HttpStatus.OK).body(service.updateStatus( id,request,"LOAN_OFFICER"));

    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<LoanResponse>> getLoansByCustomerId( @PathVariable Long customerId) {

    	return ResponseEntity.status(HttpStatus.OK).body(service.getLoansByCustomerId(customerId));
    }
    
   
}
