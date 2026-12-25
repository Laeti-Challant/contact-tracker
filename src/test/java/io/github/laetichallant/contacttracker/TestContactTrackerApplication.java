package io.github.laetichallant.contacttracker;

import org.springframework.boot.SpringApplication;

/**
 * Development entry point: starts the application with the Testcontainers-backed
 * database, so the API can be run locally without installing PostgreSQL.
 *
 * <p>Run this class instead of {@link ContactTrackerApplication} during development.
 */
public class TestContactTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.from(ContactTrackerApplication::main)
				.with(TestcontainersConfiguration.class)
				.run(args);
	}

}
