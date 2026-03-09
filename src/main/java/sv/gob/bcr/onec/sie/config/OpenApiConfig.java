package sv.gob.bcr.onec.sie.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sv.gob.bcr.onec.sie.config.properties.AppProperties;

import java.util.List;

/**
 * Configuración de OpenAPI (Swagger) para el sistema de encuestas.
 * Define la información general de la API, contactos, licencias y los servidores disponibles.
 */
@Configuration
@RequiredArgsConstructor
public class OpenApiConfig {

    private final AppProperties appProperties;

    @Bean
    public OpenAPI myOpenAPI() {
        var openapi = appProperties.getOpenapi();

        // Servidor de Desarrollo
        Server devServer = new Server();
        devServer.setUrl(openapi.getDevUrl());
        devServer.setDescription("URL del servidor en entorno de DESARROLLO");

        // Servidor de Producción
        Server prodServer = new Server();
        prodServer.setUrl(openapi.getProdUrl());
        prodServer.setDescription("URL del servidor en entorno de PRODUCCIÓN");

        // Información de contacto
        Contact contact = new Contact();
        contact.setEmail("info@bcr.gob.sv");
        contact.setName("Banco Central de Reserva de El Salvador");
        contact.setUrl("https://onec.bcr.gob.sv/");

        // Licencia
        License mitLicense = new License()
                .name("MIT License")
                .url("https://onec.bcr.gob.sv/mit/");

        // Metadata general de la API
        Info info = new Info()
                .title("Sistema Integrado de Encuestas BCR")
                .version("1.0")
                .contact(contact)
                .description("API para la gestión y ejecución de encuestas del BCR.")   
                .termsOfService("https://onec.bcr.gob.sv/terms")
                .license(mitLicense);

        return new OpenAPI()
                .info(info)
                .servers(List.of(devServer, prodServer));
    }
}
