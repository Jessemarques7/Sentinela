package br.com.sentinela.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI sentinelaOpenAPI() {
        return new OpenAPI().info(new Info()
            .title("Sentinela API")
            .description("API REST do Sentinela — monitoramento e prevenção de desastres")
            .version("1.0.0"));
    }
}
