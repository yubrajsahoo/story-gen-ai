package io.github.yubrajsahoo.story.storygenapi.unit.config;

import io.github.yubrajsahoo.story.storygenapi.annotation.UnitTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.model.openai.autoconfigure.OpenAiChatProperties;
import org.springframework.ai.model.openai.autoconfigure.OpenAiCommonProperties;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

@UnitTest
@DisplayName("Unit: OpenRouter Configuration")
class OpenRouterConfigTest {

    @Autowired
    private OpenAiCommonProperties commonProperties;

    @Autowired
    private OpenAiChatProperties chatProperties;

    @Autowired
    private ChatClient.Builder chatClientBuilder;

    @Test
    @DisplayName("Should bind OpenRouter base URL, attribution headers, and chat options")
    void shouldBindOpenRouterPropertiesAndChatClientBuilder() {
        assertThat(commonProperties.getBaseUrl()).isEqualTo("https://openrouter.ai/api/v1");
        assertThat(commonProperties.getApiKey()).isEqualTo("unit-test-dummy-key");
        assertThat(commonProperties.getCustomHeaders())
                .containsEntry("HTTP-Referer", "http://localhost:8080")
                .containsEntry("X-Title", "story-gen-api");

        assertThat(chatProperties.getModel()).isEqualTo("openrouter/free");
        assertThat(chatProperties.getTemperature()).isEqualTo(0.7);
        assertThat(chatClientBuilder).isNotNull();
    }
}
