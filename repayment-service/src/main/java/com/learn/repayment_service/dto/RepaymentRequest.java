package com.learn.repayment_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RepaymentRequest {

    @NotNull(message = "Loan id can't be null.")
    private Long loanId;

    @NotNull(message = "Paid amound can't be null.")
    private Double amountPaid;
}