package com.springboot.spring_intro.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Student Management System API",
                version = "1.0",
                description = """
                        REST APIs for Student Management System.
                        
                        ### Demo Admin Credentials
                        - **Email:** `admin@gmail.com`
                        - **Password:** `admin@100`
                        
                        ### How to Test Protected APIs
                        1. Expand **Authentication APIs** -> `POST /auth/login` -> Click **Try it out** and execute with the demo credentials above.
                        2. Copy the `accessToken` value from the response.
                        3. Click the **Authorize** button at the top right and paste **only the token** (do not include `Bearer `).
                        4. You can now test all protected endpoints.
                        """
        ),
        servers = @Server(url = "/", description = "Default Server URL"),
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER)
public class OpenApiConfig {
}
