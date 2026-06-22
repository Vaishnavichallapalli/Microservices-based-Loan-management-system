package com.learn.loan_processing_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "loan_processing")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanProcessing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long processingId;

    private Long loanId;

    private Double annualIncome;

    private Integer creditScore;

    private Double interestRate;

    private Double emi;

    private String decision;
}