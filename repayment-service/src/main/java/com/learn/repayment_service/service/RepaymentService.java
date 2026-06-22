package com.learn.repayment_service.service;

import java.util.List;

import com.learn.repayment_service.dto.RepaymentRequest;
import com.learn.repayment_service.dto.RepaymentResponse;

public interface RepaymentService {
	public RepaymentResponse makePayment(RepaymentRequest request, String role);
	public List<RepaymentResponse> getAllPayments(String role);
	public RepaymentResponse getPayment(Long id,String role);
	public List<RepaymentResponse> getRepaymentsByCustomerId(Long customerId,String role);
}
