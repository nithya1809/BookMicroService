package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
		info=@Info(
				title= "BookMicroservice",
				version="1.0",
				description="API documentation for BookMicroservice"
				)
		)
@SpringBootApplication
@EnableDiscoveryClient
public class BooksMicroServiceApplication {

	public static void main(String[] args) {
		 //System.setProperty("com.amazonaws.sdk.disableCertChecking", "true");
		SpringApplication.run(BooksMicroServiceApplication.class, args);
	}

}
