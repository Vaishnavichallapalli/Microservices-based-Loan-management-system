package com.learn.repayment_service.controller;



import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.repayment_service.dto.RepaymentRequest;
import com.learn.repayment_service.dto.RepaymentResponse;
import com.learn.repayment_service.service.RepaymentServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/repayments")
@RequiredArgsConstructor
public class RepaymentController {

    private final RepaymentServiceImpl service;

    @PostMapping
    public ResponseEntity<?>  makePayment(@RequestHeader("X-ROLE") String role, @Valid  @RequestBody RepaymentRequest request) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.makePayment(request,role));
    }

    @GetMapping
    public ResponseEntity<?> getAllPayments(@RequestHeader("X-ROLE") String role) {
    
        return ResponseEntity.status(HttpStatus.OK).body(service.getAllPayments(role));
        
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPayment(@RequestHeader("X-ROLE") String role, @PathVariable Long id) {
    	 return ResponseEntity.status(HttpStatus.OK).body(service.getPayment(id,role));
       
    }
    
    @GetMapping("/history/{customerId}")
    public ResponseEntity<List<RepaymentResponse>> getRepaymentsByCustomerId(@RequestHeader("X-ROLE")  String role, @PathVariable Long customerId) {

    	 return ResponseEntity.status(HttpStatus.OK).body(service.getRepaymentsByCustomerId(customerId,role));
         
    }
}