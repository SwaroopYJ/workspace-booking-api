package com.example.workspaceapi.workSpaceApi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import tools.jackson.databind.ObjectMapper;

@SpringBootApplication
public class WorkSpaceApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkSpaceApiApplication.class, args);
	}
	@Bean
	public ObjectMapper objectMapper(){
		return new ObjectMapper();
	}

}
