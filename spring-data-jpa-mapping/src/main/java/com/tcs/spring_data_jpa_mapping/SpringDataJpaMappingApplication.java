package com.tcs.spring_data_jpa_mapping;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

@SpringBootApplication
public class SpringDataJpaMappingApplication {

	public static void main(String[] args) {
		
		ConfigurableApplicationContext applicationContext=SpringApplication.run(SpringDataJpaMappingApplication.class, args);
		
		ConfigurableEnvironment configurableEnvironment=applicationContext.getEnvironment();
		
		String portNumber=configurableEnvironment.getProperty("server.port");
		
		System.out.println("your spring boot server is running on port = " +portNumber);
	}

}
