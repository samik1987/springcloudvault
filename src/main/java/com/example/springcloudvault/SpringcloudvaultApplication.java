package com.example.springcloudvault;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringcloudvaultApplication {

	@Value("${spring.datasource.password}")
	private String dbPassword;

	public static void main(String[] args) {
		SpringApplication.run(SpringcloudvaultApplication.class, args);
		//System.out.println("DB password from vault :" + dbPassword);
	}

	@PostConstruct
	public void printPassword() {
		System.out.println("DB password from vault : " + dbPassword);
	}

}
