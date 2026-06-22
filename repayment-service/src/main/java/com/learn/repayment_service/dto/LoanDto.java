package com.learn.repayment_service.dto;

import java.math.BigDecimal;

import lombok.Data;


@Data
public class LoanDto {

    private Long loanId;

    private Long customerId;

    private String customerName;

    private String loanType;

    private BigDecimal loanAmount;

    private Integer tenureMonths;

    private String status;
}
