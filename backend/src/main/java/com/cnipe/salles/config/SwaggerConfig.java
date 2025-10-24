package com.cnipe.salles.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI cnipeOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Cnipe API - Gestion des Branches, Salles, Matériels et Utilisateurs")
                        .description("API pour superviser les branches d’une entreprise, gérer les salles, matériels et utilisateurs")
                        .version("1.0.0")
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")));
    }
}