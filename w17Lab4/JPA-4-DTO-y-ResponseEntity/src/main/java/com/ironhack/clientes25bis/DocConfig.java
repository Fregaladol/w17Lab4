package com.ironhack.clientes25bis;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DocConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                    .title("Empleados Ironhack")
                    .version("2.0.0")
                    .description("CRUD de empleados con soporte para múltiples teléfonos por empleado."));
    }
}
