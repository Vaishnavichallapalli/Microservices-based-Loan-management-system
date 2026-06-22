package com.learn.loan_service.dto;


import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.learn.loan_service.entity.LoanStatus;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoanResponse {

    private Long loanId;

    private Long customerId;

    private String customerName;

    private String loanType;

    private BigDecimal loanAmount;

    private Integer tenureMonths;

    private LocalDate applicationDate;

    private LoanStatus status;
}