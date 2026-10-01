package com.google.spring_boot_rest_api_crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
		info = @Info(
				title = "My-Product-Management-REST-APIs",
				summary = "this project maintains the proudcts details in db via rest-api",
				version = "2.0",
				description = "hjasgdfjsbjdbssytfwfsdvsdhjdv ajbdskv"
				)
		)
@SpringBootApplication
public class SpringBootRestApiCrudApplication {

	public static void main(String[] args) {
		
		System.out.println("Starting My Spring Boot REST API CRUD Application...");
		
		ConfigurableApplicationContext context=SpringApplication.run(SpringBootRestApiCrudApplication.class, args);
		
		ConfigurableEnvironment environment=context.getEnvironment();
		
		String port=environment.getProperty("server.port");
		
		System.out.println("My Spring Boot REST API CRUD Application is running on http://localhost:"+port);
	
	}

}
