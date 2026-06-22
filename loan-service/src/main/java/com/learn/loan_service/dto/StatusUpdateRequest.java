package com.learn.loan_service.dto;

import com.learn.loan_service.entity.LoanStatus;

import lombok.Data;

@Data
public class StatusUpdateRequest {

	
    private LoanStatus status;
}