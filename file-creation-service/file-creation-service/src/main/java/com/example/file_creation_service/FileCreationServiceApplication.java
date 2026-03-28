package com.example.file_creation_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class FileCreationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FileCreationServiceApplication.class, args);
	}
}
