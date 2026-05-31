package com.portfolio.taskmanager.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures the OpenAPI / Swagger documentation metadata.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskManagerOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Task Manager API")
                        .description("A production-grade RESTful Task Management API built with Spring Boot")
                        .version("1.0.0")
                        .contact(new Contact().name("Portfolio Project"))
                        .license(new License().name("MIT").url("https://opensource.org/licenses/MIT")));
    }
}
