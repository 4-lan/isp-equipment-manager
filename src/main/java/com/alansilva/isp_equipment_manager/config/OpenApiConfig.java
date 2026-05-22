package com.alansilva.isp_equipment_manager.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "ISP Equipment Manager API",
                version = "1.0",
                description = "API for managing ISP equipments",
                contact = @Contact(
                        name = "Alan Silva",
                        email = "alansilva@example.com"
                ),
                license = @License(
                        name = "MIT"
                )
        )
)
public class OpenApiConfig {
}
