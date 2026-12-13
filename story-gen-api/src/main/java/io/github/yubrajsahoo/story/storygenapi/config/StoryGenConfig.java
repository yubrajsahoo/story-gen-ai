package io.github.yubrajsahoo.story.storygenapi.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures the shared Spring AI {@link ChatClient} bean for the application.
 *
 * @author Yubraj Sahoo
 */
@Configuration
public class StoryGenConfig {

    /**
     * Creates a default {@link ChatClient} instance from the auto-configured builder.
     *
     * @param chatClientBuilder Spring AI builder pre-configured with OpenRouter/OpenAI properties
     * @return ready-to-use {@link ChatClient} bean
     */
    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
        return chatClientBuilder.build();
    }
}
