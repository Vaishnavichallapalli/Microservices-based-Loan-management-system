package com.learn.loan_service.service;

import java.util.List;

import com.learn.loan_service.dto.LoanRequest;
import com.learn.loan_service.dto.LoanResponse;
import com.learn.loan_service.dto.StatusUpdateRequest;

public interface LoanService {

	 public LoanResponse submitLoan(LoanRequest request) ;
	 public LoanResponse getLoan(Long id);
	 public List<LoanResponse> getAllLoans();
	 public LoanResponse updateStatus( Long loanId, StatusUpdateRequest request,String role);
	 public List<LoanResponse> getLoansByCustomerId(Long customerId);
}
