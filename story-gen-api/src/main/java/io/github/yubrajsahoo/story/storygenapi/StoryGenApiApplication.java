package io.github.yubrajsahoo.story.storygenapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class StoryGenApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(StoryGenApiApplication.class, args);
    }

}
