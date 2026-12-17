package com.transport.transportcompany.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI transportCompanyOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Transport Company API")
                        .description(
                                "REST API for managing transportation companies"
                        )
                        .version("1.0.0"));
    }
}
