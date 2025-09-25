package com.example.creditcard.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.OpenAPI;
//
//@Configuration
//public class SwaggerSecurityConfig {
//    @Bean
//    public OpenAPI secureOpenAPI() {
//        return new OpenAPI()
//                .components(new Components().addSecuritySchemes("basicAuth",
//                        new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("basic")))
//                .addSecurityItem(new SecurityRequirement().addList("basicAuth"));
//    }
//}
