package com.example.shortener.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
  @Bean
  public OpenAPI apiInfo() {
    return new OpenAPI()
        .info(new Info().title("URL Shortener API").version("v1").description("Spring Boot URL shortener"))
        .externalDocs(new ExternalDocumentation().description("Project").url("https://example.com"));
  }
}
