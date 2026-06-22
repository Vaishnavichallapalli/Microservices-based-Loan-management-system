package com.learn.loan_service.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.loan_service.entity.Loan;

public interface LoanRepository  extends JpaRepository<Loan, Long> {
	List<Loan> findByCustomerId(Long customerId);
}
