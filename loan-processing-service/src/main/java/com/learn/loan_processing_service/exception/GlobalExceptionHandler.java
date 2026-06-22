package com.learn.loan_processing_service.exception;

import java.time.LocalDateTime;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.learn.loan_processing_service.dto.ErrorResponse;




@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler( ProcessingException.class)
    public ResponseEntity<ErrorResponse> handleProcessing( ProcessingException ex) {

    	ErrorResponse error= new ErrorResponse(
				LocalDateTime.now(),
				HttpStatus.BAD_REQUEST.value(),
				ex.getMessage()
				);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(error);
    }
    @ExceptionHandler( ForbiddenException.class)
    public ResponseEntity<ErrorResponse> handleForbiddenException(ForbiddenException ex) {
    	System.out.println("handling forbidden exception");
    	ErrorResponse error= new ErrorResponse(
				LocalDateTime.now(),
				HttpStatus.FORBIDDEN.value(),
				ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex) {

    	ErrorResponse error= new ErrorResponse(
				LocalDateTime.now(),
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				ex.getMessage());
        return ResponseEntity
                .status( HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }
}