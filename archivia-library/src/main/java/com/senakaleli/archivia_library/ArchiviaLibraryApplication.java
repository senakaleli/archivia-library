package com.senakaleli.archivia_library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@ComponentScan(basePackages = {"com.senakaleli"})
@EntityScan(basePackages = {"com.senakaleli"})
@EnableJpaRepositories(basePackages = {"com.senakaleli"})
@SpringBootApplication
public class ArchiviaLibraryApplication {

	public static void main(String[] args) {
		SpringApplication.run(ArchiviaLibraryApplication.class, args);
	}

}
