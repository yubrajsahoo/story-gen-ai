package io.github.yubrajsahoo.story_gen_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Story Generator Spring Boot API application.
 */
@SpringBootApplication
public class StoryGenApiApplication {

	/**
	 * Launches the Spring Boot application context.
	 *
	 * @param args command-line arguments passed to the application
	 */
	public static void main(String[] args) {
		SpringApplication.run(StoryGenApiApplication.class, args);
	}

}
