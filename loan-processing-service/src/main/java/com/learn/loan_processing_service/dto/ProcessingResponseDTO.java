package com.learn.loan_processing_service.dto;

import lombok.*;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProcessingResponseDTO {

    private Long loanId;

    private String decision;

    private Double interestRate;

    private Double emi;

    private List<RepaymentScheduleDTO> schedule;
}