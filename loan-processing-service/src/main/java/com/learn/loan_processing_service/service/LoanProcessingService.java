package com.learn.loan_processing_service.service;

import com.learn.loan_processing_service.dto.LoanRequestDTO;
import com.learn.loan_processing_service.dto.ProcessingResponseDTO;

public interface LoanProcessingService {

	public ProcessingResponseDTO processLoan( LoanRequestDTO request,String role);
}
