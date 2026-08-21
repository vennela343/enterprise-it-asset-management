package com.company.enterpriseitassetmanagement.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI enterpriseAssetOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Enterprise IT Asset Management API")
                        .description("REST API for managing IT Assets using Spring Boot")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Maisan Vennela")
                                .email("vennelayadav343@gmail.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation"));
    }
}