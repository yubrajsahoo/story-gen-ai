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
 * Marks a unit test that loads the Spring Boot test context offline without hitting external services.
 *
 * <p>Tests annotated with {@code @UnitTest} are tagged with {@code "unit"}, configured with
 * {@code unit-test.properties}, mock external services/clients with {@code @MockitoBean}, and never mock
 * internal application services.</p>
 *
 * @author Yubraj Sahoo
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Tag("unit")
@SpringBootTest
@TestPropertySource(locations = "classpath:unit-test.properties")
public @interface UnitTest {
}
