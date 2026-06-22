package com.learn.repayment_service.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.learn.repayment_service.dto.LoanDto;

@FeignClient(name = "LOAN-SERVICE")
public interface LoanServiceClient {

    @GetMapping("/loans/customer/{customerId}")
    List<LoanDto> getLoansByCustomerId(@PathVariable Long customerId);
}
