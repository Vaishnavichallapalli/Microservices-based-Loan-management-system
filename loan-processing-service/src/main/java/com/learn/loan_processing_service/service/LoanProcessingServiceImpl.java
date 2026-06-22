package com.learn.loan_processing_service.service;


import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import com.learn.loan_processing_service.dto.LoanRequestDTO;
import com.learn.loan_processing_service.dto.ProcessingResponseDTO;
import com.learn.loan_processing_service.dto.RepaymentScheduleDTO;
import com.learn.loan_processing_service.entity.LoanProcessing;
import com.learn.loan_processing_service.exception.ForbiddenException;
import com.learn.loan_processing_service.feign.LoanServiceClient;
import com.learn.loan_processing_service.repository.ProcessingRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
public class LoanProcessingServiceImpl implements LoanProcessingService{

    private static final Logger log = LoggerFactory.getLogger(LoanProcessingServiceImpl.class);

    private final ProcessingRepository repository;

    private final LoanServiceClient loanServiceClient;
    
   

    @Override
    public ProcessingResponseDTO processLoan( LoanRequestDTO request,String role) {
    	checkRole(role);
        boolean eligible = request.getAnnualIncome() >= 300000	&& request.getCreditScore() >= 650;

        String decision =  eligible ? "APPROVED" : "REJECTED";

        double interestRate = eligible ? 8.5 : 0;

        double emi = 0;

        if (eligible) {

            emi = calculateEMI(request.getLoanAmount(), interestRate, request.getTenureMonths());

            Map<String,String> status = new HashMap<>();

            status.put("status",  "APPROVED");
           
       updateLoanStatus(request.getLoanId(), status);
        }

        LoanProcessing processing =
                LoanProcessing.builder()
                        .loanId(request.getLoanId())
                        .annualIncome(  request.getAnnualIncome())
                        .creditScore(  request.getCreditScore())
                        .interestRate(interestRate)
                        .emi(emi)
                        .decision(decision)
                        .build();

        repository.save(processing);

        List<RepaymentScheduleDTO>  schedules = generateSchedule(request.getTenureMonths(),emi);

        log.info( "Loan Processed {}",  request.getLoanId());

        return ProcessingResponseDTO
                .builder()
                .loanId(request.getLoanId())
                .decision(decision)
                .interestRate(interestRate)
                .emi(emi)
                .schedule(schedules)
                .build();
    }
    
 

    private double calculateEMI( double principal, double annualRate, int months) {

        double monthlyRate = annualRate / (12 * 100);

        return (principal * monthlyRate * Math.pow( 1 + monthlyRate, months))
        		/ (Math.pow( 1 + monthlyRate, months) - 1);
    }

    private List<RepaymentScheduleDTO>  generateSchedule(int months,double emi) {

        List<RepaymentScheduleDTO>  list = new ArrayList<>();

        for(int i=1;i<=months;i++) {
            list.add( new RepaymentScheduleDTO(i, emi));
        }

        return list;
    }
    
  
    
    private void checkRole(String role) {
 
    	 if (!role.equals("LOAN_OFFICER") && !role.equals( "ADMIN")) {
    		 
 	        throw new ForbiddenException("Access Denied");
 	    }
    	 
    }
    
    @CircuitBreaker(name = "loanService",fallbackMethod = "updateLoanStatusFallback")
    private void updateLoanStatus(Long id,Map<String,String> status) {
    	loanServiceClient.internalStatusUpdate(id,status);
    }
    public ProcessingResponseDTO updateLoanStatusFallback( Long id,Map<String,String> status,
              Exception ex) {

          return ProcessingResponseDTO
                  .builder()
                  .loanId(id)
                  .decision("SERVICE_UNAVAILABLE")
                  .interestRate(0.0)
                  .emi(0.0)
                  .build();
      }
}