package ua.opnu.labwork2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI conferenceHallBookingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Backend-сервіс управління бронюванням конференц-залів")
                        .version("1.0.0")
                        .description("""
                                REST API для управління системою бронювання конференц-залів у готелях або бізнес-центрах.
                                Система дозволяє працювати з організаторами, залами, подіями, бронюваннями та аналітичними даними.
                                Backend-додаток реалізовано за допомогою Spring Boot, REST-контролерів, DTO, сервісного шару та бази даних.
                                Документація API створена за допомогою Springdoc OpenAPI та Swagger UI.
                                """)
                        .contact(new Contact()
                                .name("Кафедра інформаційних систем, Одеська політехніка")
                                .email("student@op.edu.ua")));
    }
}