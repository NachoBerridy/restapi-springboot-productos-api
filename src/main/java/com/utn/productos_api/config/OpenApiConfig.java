package com.utn.productos_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de OpenAPI (Swagger) para la documentación de la API REST.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API REST de Productos")
                        .version("1.0.0")
                        .description("API REST para la gestión de productos con operaciones CRUD completas. " +
                                "Permite crear, leer, actualizar y eliminar productos, así como filtrar por categoría.")
                        .contact(new Contact()
                                .name("UTN - Tecnicatura en Programación")
                                .email("soporte@utn.edu.ar")
                                .url("https://www.utn.edu.ar"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Servidor de Desarrollo"),
                        new Server()
                                .url("https://api.productos.com")
                                .description("Servidor de Producción")));
    }
}
