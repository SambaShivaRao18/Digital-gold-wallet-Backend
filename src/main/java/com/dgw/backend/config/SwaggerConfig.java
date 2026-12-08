package com.dgw.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI digitalGoldWalletOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Digital Gold Wallet Backend API")
                        .version("1.0")
                        .description("REST API for Digital Gold Wallet Management System"));
    }
}