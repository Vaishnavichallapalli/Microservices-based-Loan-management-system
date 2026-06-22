package com.learn.loan_service.entity;


import jakarta.persistence.*;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "loans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    private Long customerId;

    private String customerName;

    private String loanType;

    private BigDecimal loanAmount;

    private Integer tenureMonths;

    private LocalDate applicationDate;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;
}
