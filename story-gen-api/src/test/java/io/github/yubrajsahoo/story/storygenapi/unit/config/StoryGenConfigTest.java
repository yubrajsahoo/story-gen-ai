package io.github.yubrajsahoo.story.storygenapi.unit.config;

import io.github.yubrajsahoo.story.storygenapi.annotation.UnitTest;
import io.github.yubrajsahoo.story.storygenapi.config.StoryGenConfig;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

@UnitTest
@DisplayName("Unit: ChatClient Configuration")
class StoryGenConfigTest {

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private ChatClient.Builder chatClientBuilder;

    @Test
    @DisplayName("Should expose ChatClient bean built from ChatClient.Builder")
    void shouldExposeChatClientBean() {
        StoryGenConfig config = new StoryGenConfig();

        assertThat(chatClient).isNotNull();
        assertThat(config.chatClient(chatClientBuilder)).isNotNull();
    }
}
