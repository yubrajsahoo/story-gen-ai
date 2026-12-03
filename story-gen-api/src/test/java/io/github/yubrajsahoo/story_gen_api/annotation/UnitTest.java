package io.github.yubrajsahoo.story_gen_api.annotation;

import org.junit.jupiter.api.Tag;
import org.springframework.test.context.ActiveProfiles;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a unit test class executed during normal builds.
 * Combine with {@code @SpringBootTest} and {@code @MockitoBean} when mocking external Spring/DB/service/LLM beans.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Tag("unit")
@ActiveProfiles("unit")
public @interface UnitTest {
}
