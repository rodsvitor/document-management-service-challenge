package com.clara.ops.challenge.document_management_service_challenge.infrastructure.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Document Management API",
        version = "1.0.0",
        description = "API for uploading, searching, and downloading large PDF documents"
    )
)
public class OpenApiConfig {}
