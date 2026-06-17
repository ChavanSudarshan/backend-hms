package com.hms.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendHmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendHmsApplication.class, args);
		System.out.println("Hospital Backend Is In Running......");
	}

}