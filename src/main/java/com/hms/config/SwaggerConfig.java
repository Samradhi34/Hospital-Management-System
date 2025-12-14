package com.hms.config;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;

@Configuration
public class SwaggerConfig {
	
	@Bean
	 OpenAPI myCustomConfig() {
		return new OpenAPI()
				.info(
						new Info()
						.title("Hospital Management System API's")
						.description("By Samradhi pandit")
		         )
				.servers(
						Arrays.asList(
						    (new Server().url("http://localhost:8081").description("local")),
						    (new Server().url("http://localhost:8082").description("live"))
					     )
				).tags(Arrays.asList(
						new Tag().name("Patient-Controller-API's"),
						new Tag().name("Doctor-Controller-API's"),
						new Tag().name("Appointment-Controller-API's"),
						new Tag().name("Insurance-Controller-API's")
					   )
				).addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
				.components(new Components().addSecuritySchemes("bearerAuth",
						new SecurityScheme()
						.type(SecurityScheme.Type.HTTP)
						.scheme("bearer")
						.bearerFormat("JWT")
						.in(SecurityScheme.In.HEADER)
						.name("Authoriztion")
				));
	}

}
