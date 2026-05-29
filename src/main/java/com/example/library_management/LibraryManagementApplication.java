package com.example.library_management;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LibraryManagementApplication {

	private static final Logger logger =
			LoggerFactory.getLogger(LibraryManagementApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementApplication.class, args);
	}

	@Bean
	CommandLineRunner run() {
		return args -> {
			logger.info(" Library Management System Started Successfully");
		};
	}
}