package com.epam.librarycatalog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class LibrarycatalogApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibrarycatalogApplication.class, args);
	}

}
