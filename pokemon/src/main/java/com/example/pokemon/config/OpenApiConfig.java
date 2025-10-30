package com.example.pokemon.config;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
  @Bean
  GroupedOpenApi pokemonApi() {
    return GroupedOpenApi.builder()
        .group("pokemon")
        .pathsToMatch("/api/**")
        .addOpenApiCustomizer(openApi -> openApi.setInfo(
            new Info().title("Pokemon API")
                .description("Cached Pokemon with computed weaknesses")
                .version("1.0.0")
                .contact(new Contact().name("Team").email("team@example.com"))
        ))
        .build();
  }
}