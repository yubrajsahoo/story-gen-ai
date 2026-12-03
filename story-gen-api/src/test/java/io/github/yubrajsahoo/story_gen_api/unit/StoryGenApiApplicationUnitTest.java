package io.github.yubrajsahoo.story_gen_api.unit;

import io.github.yubrajsahoo.story_gen_api.StoryGenApiApplication;
import io.github.yubrajsahoo.story_gen_api.annotation.UnitTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;

@UnitTest
@DisplayName("Unit: StoryGenApiApplication Entrypoint")
class StoryGenApiApplicationUnitTest {

    @Test
    @DisplayName("Should Delegate main Invocation To SpringApplication.run")
    void main_validArgs_invokesSpringApplicationRun() {
        // Arrange: stub static SpringApplication.run so main does not boot a full context
        String[] args = {"--spring.profiles.active=unit"};
        ConfigurableApplicationContext mockContext = mock(ConfigurableApplicationContext.class);

        try (MockedStatic<SpringApplication> mockedSpringApp = mockStatic(SpringApplication.class)) {
            mockedSpringApp.when(() -> SpringApplication.run(StoryGenApiApplication.class, args))
                    .thenReturn(mockContext);

            // Act: invoke application main entrypoint
            StoryGenApiApplication.main(args);

            // Assert: verify SpringApplication.run was invoked with the application class and args
            mockedSpringApp.verify(() -> SpringApplication.run(StoryGenApiApplication.class, args));
            assertNotNull(new StoryGenApiApplication());
        }
    }
}
