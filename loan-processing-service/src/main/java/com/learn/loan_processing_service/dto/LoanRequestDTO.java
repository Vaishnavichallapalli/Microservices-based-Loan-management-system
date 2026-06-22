package com.learn.loan_processing_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoanRequestDTO {

	@NotNull(message = "Loan id can't be null.")
    private Long loanId;
	@NotNull(message = "Annual income can't be null.")
    private Double annualIncome;
	@NotNull(message = "Credit score can't be null.")
    private Integer creditScore;
	@NotNull(message = "Loan Amount can't be null.")
    private Double loanAmount;
	@NotNull(message = "Tenure months can't be null.")
    private Integer tenureMonths;
}