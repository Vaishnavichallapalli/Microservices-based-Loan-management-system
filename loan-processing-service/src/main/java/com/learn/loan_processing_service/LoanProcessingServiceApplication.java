package com.learn.loan_processing_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class LoanProcessingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoanProcessingServiceApplication.class, args);
	}

}
