package com.learn.repayment_service.service;
import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.learn.repayment_service.client.LoanServiceClient;
import com.learn.repayment_service.dto.LoanDto;
import com.learn.repayment_service.dto.RepaymentRequest;
import com.learn.repayment_service.dto.RepaymentResponse;
import com.learn.repayment_service.entity.Repayment;
import com.learn.repayment_service.exception.ForbiddenException;
import com.learn.repayment_service.exception.RepaymentNotFoundException;
import com.learn.repayment_service.repository.RepaymentRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RepaymentServiceImpl implements RepaymentService{

    private static final Logger log =
            LoggerFactory.getLogger(RepaymentServiceImpl.class);

    private final RepaymentRepository repository;
    private final LoanServiceClient loanClient;

    @Override
    public RepaymentResponse makePayment(RepaymentRequest request, String role) {
    	checkRole(role);
        Repayment repayment = Repayment.builder()
                .loanId(request.getLoanId())
                .amountPaid(request.getAmountPaid())
                .paymentDate(LocalDate.now())
                .paymentStatus("SUCCESS")
                .build();

        Repayment saved = repository.save(repayment);

        log.info("Payment completed for Loan ID {}",
                saved.getLoanId());

        return map(saved);
    }

    @Override
    public List<RepaymentResponse> getAllPayments(String role) {
    	
    	checkRole(role);
        return repository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public RepaymentResponse getPayment(Long id,String role) {
    	checkRole(role);
        Repayment repayment =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RepaymentNotFoundException(
                                        "Payment Not Found"));

        return map(repayment);
    }
   
    
	@Override
	public List<RepaymentResponse> getRepaymentsByCustomerId(Long customerId,String role) {
		checkRole(role);
	    List<LoanDto> loans = getLoansByCustomerId(customerId);

	    List<Long> loanIds =  loans.stream()
	    						.map(LoanDto::getLoanId)
	    						.toList();

	    return repository
	            .findByLoanIdIn(loanIds)
	            .stream()
	            .map(this::map)
	            .toList();
	}
	
	 @CircuitBreaker( name = "loanService", fallbackMethod = "loanServiceFallback")
	    private List<LoanDto> getLoansByCustomerId(Long customerId){
	     return	loanClient.getLoansByCustomerId(customerId);
	    }
	    
	    public List<RepaymentResponse>loanServiceFallback( Long customerId,String role, Exception ex) {
			
		    return Collections.emptyList();
		}
	
	

    private RepaymentResponse map( Repayment repayment) {

        return RepaymentResponse.builder()
                .repaymentId(repayment.getRepaymentId())
                .loanId(repayment.getLoanId())
                .amountPaid(repayment.getAmountPaid())
                .paymentDate(repayment.getPaymentDate())
                .paymentStatus(
                        repayment.getPaymentStatus())
                .build();
    }
    

    
    private void checkRole(String role) {
    	if (!role.equals("CUSTOMER") && !role.equals("ADMIN")) {
    		throw new ForbiddenException("Access Denied");
    	}
    }


}