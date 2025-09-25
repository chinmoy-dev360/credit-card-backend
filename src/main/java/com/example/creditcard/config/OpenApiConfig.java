package com.example.creditcard.config;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI creditCardOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Credit Card Management API")
                        .description("Spring Boot REST API for managing credit cards and transactions")
                        .version("1.0.0")
                        .contact(new Contact().name("Chinmoy")));
    }
}
