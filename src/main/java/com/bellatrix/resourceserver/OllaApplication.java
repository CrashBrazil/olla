package com.bellatrix.resourceserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.bellatrix")
@EntityScan(basePackages = {
		"com.bellatrix.resourceserver.entity",
		"com.bellatrix.authorizationserver.entity",
		"com.bellatrix.config.entity"
})
@EnableJpaRepositories(basePackages = {
		"com.bellatrix.resourceserver.repository",
		"com.bellatrix.authorizationserver.repository"
})
public class OllaApplication {


	public static void main(String[] args) {
		SpringApplication.run(OllaApplication.class, args);
	}

}
