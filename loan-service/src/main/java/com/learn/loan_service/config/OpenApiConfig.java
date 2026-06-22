package com.learn.loan_service.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI() .info(new Info()
                        .title("Loan Service")
                        .version("1.0")
                        .description( "Loan Management APIs"));
    }
}
