package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication(scanBasePackages = "com.example")
@EntityScan("com.example.entity")
public class SpringBootAppExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootAppExampleApplication.class, args);
	}

}
