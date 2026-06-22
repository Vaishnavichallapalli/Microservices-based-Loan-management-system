package com.learn.repayment_service.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.repayment_service.entity.Repayment;

public interface RepaymentRepository  extends JpaRepository<Repayment, Long> {
	List<Repayment> findByLoanIdIn( List<Long> loanIds);
}