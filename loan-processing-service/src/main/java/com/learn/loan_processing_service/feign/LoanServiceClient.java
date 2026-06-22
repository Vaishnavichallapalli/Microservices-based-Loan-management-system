package com.learn.loan_processing_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "LOAN-SERVICE")
public interface LoanServiceClient {

    @PutMapping("/loans/{id}/status-update")
    Object internalStatusUpdate( @PathVariable Long id, @RequestBody Object request);
}