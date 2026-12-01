package com.example.practice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
                title = "Система выдачи микрокредитов",
                description = "Система процессинга ",
                contact = @Contact(
                        name = "Vlad",
                        email = "vlad58r@gmail.com"
                )
        )
)
public class SwaggerConf {}
