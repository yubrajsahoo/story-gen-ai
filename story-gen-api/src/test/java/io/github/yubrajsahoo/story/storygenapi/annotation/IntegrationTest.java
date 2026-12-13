package io.github.yubrajsahoo.story.storygenapi.annotation;

import org.junit.jupiter.api.Tag;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks an integration test that connects to actual external services (for example, OpenAI or real databases).
 *
 * <p>Tests annotated with {@code @IntegrationTest} are tagged with {@code "integration"}, configured with
 * {@code integration-test.properties}, and excluded from default builds such as {@code mvn clean install}.</p>
 *
 * @author Yubraj Sahoo
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Tag("integration")
@SpringBootTest
@TestPropertySource(locations = "classpath:integration-test.properties")
public @interface IntegrationTest {
}
