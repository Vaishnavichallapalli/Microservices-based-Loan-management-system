package com.learn.loan_processing_service.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.loan_processing_service.entity.LoanProcessing;

public interface ProcessingRepository
        extends JpaRepository<LoanProcessing,Long> {
}