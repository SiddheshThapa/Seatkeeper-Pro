package com.seatkeeper.config;


import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI().info(new Info()
                .title("seatkeeper-pro API")
                .version("v1")
                .description("Minimal ticketing API with holds, booking, messaging, and metrics."));
    }
}