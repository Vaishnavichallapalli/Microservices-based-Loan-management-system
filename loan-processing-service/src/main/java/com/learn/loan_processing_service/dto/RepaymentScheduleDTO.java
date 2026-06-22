package com.learn.loan_processing_service.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RepaymentScheduleDTO {

    private Integer month;

    private Double emi;
}