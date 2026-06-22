package com.learn.loan_service.dto;

import jakarta.validation.constraints.*;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class LoanRequest {

    @NotNull(message = "Customer id can't be null.")
    private Long customerId;

    @NotBlank(message = "Customer name is mandatory")
    private String customerName;

    @NotBlank(message = "Loan type is mandatory")
    private String loanType;

    @NotNull(message = "Loan amount can't be null")
    @DecimalMin("1000.0")
    private BigDecimal loanAmount;

    @NotNull(message = "Tenure months can't be null.")
    @Min(1)
    private Integer tenureMonths;
}
