package com.learn.loan_service.service;

import lombok.RequiredArgsConstructor;

import org.slf4j.*;

import org.springframework.stereotype.Service;

import com.learn.loan_service.dto.LoanRequest;
import com.learn.loan_service.dto.LoanResponse;
import com.learn.loan_service.dto.StatusUpdateRequest;
import com.learn.loan_service.entity.Loan;
import com.learn.loan_service.entity.LoanStatus;
import com.learn.loan_service.exceptions.ForbiddenException;
import com.learn.loan_service.exceptions.LoanNotFoundException;
import com.learn.loan_service.repository.LoanRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService{

    private static final Logger log =
            LoggerFactory.getLogger(LoanServiceImpl.class);

    private final LoanRepository repository;

    @Override
    public LoanResponse submitLoan(LoanRequest request) {

        Loan loan = Loan.builder()
                .customerId(request.getCustomerId())
                .customerName(request.getCustomerName())
                .loanType(request.getLoanType())
                .loanAmount(request.getLoanAmount())
                .tenureMonths(request.getTenureMonths())
                .applicationDate(LocalDate.now())
                .status(LoanStatus.PENDING)
                .build();

        Loan savedLoan =
                repository.save(loan);

        log.info("Loan Application Created : {}",
                savedLoan.getLoanId());

        return map(savedLoan);
    }

    @Override
    public LoanResponse getLoan(Long id) {

        Loan loan = repository.findById(id)
                .orElseThrow(
                        () -> new LoanNotFoundException(
                                "Loan Not Found"));

        return map(loan);
    }

    @Override
    public List<LoanResponse> getAllLoans() {

        return repository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public LoanResponse updateStatus( Long loanId, StatusUpdateRequest request,String role) {
    	checkRole( role,"LOAN_OFFICER");
        Loan loan = repository.findById(loanId)
                .orElseThrow(
                        () -> new LoanNotFoundException(
                                "Loan Not Found"));

        loan.setStatus(request.getStatus());

        repository.save(loan);

        log.info("Loan Status Updated : {}",
                loanId);

        return map(loan);
    }

    private LoanResponse map( Loan loan) {

        return LoanResponse.builder()
                .loanId(loan.getLoanId())
                .customerId(loan.getCustomerId())
                .customerName(loan.getCustomerName())
                .loanType(loan.getLoanType())
                .loanAmount(loan.getLoanAmount())
                .tenureMonths(loan.getTenureMonths())
                .applicationDate(
                        loan.getApplicationDate())
                .status(loan.getStatus())
                .build();
    }
    
    private void checkRole(String role,String requiredRole) {

        if (!role.equals(requiredRole) && !role.equals("ADMIN")) {
        	throw new ForbiddenException("Access denied");
        }
    }

	@Override
	public List<LoanResponse> getLoansByCustomerId(
	        Long customerId) {

	    return repository.findByCustomerId(customerId)
	            .stream()
	            .map(this::map)
	            .toList();
	}
}
