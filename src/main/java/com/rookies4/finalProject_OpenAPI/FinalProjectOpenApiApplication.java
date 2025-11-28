package com.rookies4.finalProject_OpenAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.rookies4.finalProject_OpenAPI.config.KisApiProperties;

@SpringBootApplication
@EntityScan(basePackages = "com.rookies4.finalProject_OpenAPI.entity")
@EnableConfigurationProperties(KisApiProperties.class)
public class FinalProjectOpenApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinalProjectOpenApiApplication.class, args);
	}

}
