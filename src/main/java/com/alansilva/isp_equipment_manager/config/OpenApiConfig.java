package com.alansilva.isp_equipment_manager.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer"
)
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
