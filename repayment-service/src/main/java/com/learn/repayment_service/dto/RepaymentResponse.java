package com.learn.repayment_service.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RepaymentResponse {

    private Long repaymentId;

    private Long loanId;

    private Double amountPaid;

    private LocalDate paymentDate;

    private String paymentStatus;
}