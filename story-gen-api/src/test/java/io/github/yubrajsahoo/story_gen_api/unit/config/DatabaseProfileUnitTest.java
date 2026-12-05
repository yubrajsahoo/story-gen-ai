package io.github.yubrajsahoo.story_gen_api.unit.config;

import io.github.yubrajsahoo.story_gen_api.annotation.UnitTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.env.MockEnvironment;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@UnitTest
@DisplayName("Unit: Database Profile YAML Configuration")
class DatabaseProfileUnitTest {

    private final YamlPropertySourceLoader yamlLoader = new YamlPropertySourceLoader();

    @Test
    @DisplayName("Should Default Active Profile To dev In Base application.yaml")
    void baseConfig_defaultProfile_isDev() throws IOException {
        // Arrange: load base application.yaml into a mock environment
        MockEnvironment env = loadYaml("application.yaml");

        // Act: resolve default profile and JPA open-in-view
        String defaultProfile = env.getProperty("spring.profiles.default");
        Boolean openInView = env.getProperty("spring.jpa.open-in-view", Boolean.class);

        // Assert: base config defaults to dev and disables open-in-view
        assertEquals("dev", defaultProfile);
        assertEquals(Boolean.FALSE, openInView);
    }

    @Test
    @DisplayName("Should Configure H2 File AUTO_SERVER And Env Credentials In Dev Profile")
    void devConfig_h2AndCredentials_resolvedFromEnv() throws IOException {
        // Arrange: load application-dev.yaml with mock dev credentials
        MockEnvironment env = loadYaml("application-dev.yaml")
                .withProperty("DEV_DB_USERNAME", "dev_user")
                .withProperty("DEV_DB_PASSWORD", "dev_secret");

        // Act: resolve datasource and H2 properties
        String url = env.getProperty("spring.datasource.url");
        String driver = env.getProperty("spring.datasource.driver-class-name");
        String username = env.getProperty("spring.datasource.username");
        String password = env.getProperty("spring.datasource.password");
        Boolean consoleEnabled = env.getProperty("spring.h2.console.enabled", Boolean.class);
        String ddlAuto = env.getProperty("spring.jpa.hibernate.ddl-auto");

        // Assert: H2 file URL supports AUTO_SERVER=TRUE and binds env credentials
        assertEquals("jdbc:h2:file:./data/storygendb;AUTO_SERVER=TRUE", url);
        assertEquals("org.h2.Driver", driver);
        assertEquals("dev_user", username);
        assertEquals("dev_secret", password);
        assertTrue(Boolean.TRUE.equals(consoleEnabled));
        assertEquals("update", ddlAuto);
    }

    @Test
    @DisplayName("Should Configure PostgreSQL And Validate Schema In Prod Profile")
    void prodConfig_postgresqlAndCredentials_resolvedFromEnv() throws IOException {
        // Arrange: load application-prod.yaml with mock prod PostgreSQL env vars
        MockEnvironment env = loadYaml("application-prod.yaml")
                .withProperty("DB_URL", "jdbc:postgresql://prod-db:5432/story_gen")
                .withProperty("DB_USERNAME", "prod_user")
                .withProperty("DB_PASSWORD", "prod_secret");

        // Act: resolve datasource and JPA properties
        String url = env.getProperty("spring.datasource.url");
        String driver = env.getProperty("spring.datasource.driver-class-name");
        String username = env.getProperty("spring.datasource.username");
        String password = env.getProperty("spring.datasource.password");
        Boolean showSql = env.getProperty("spring.jpa.show-sql", Boolean.class);
        String ddlAuto = env.getProperty("spring.jpa.hibernate.ddl-auto");

        // Assert: prod uses PostgreSQL from env vars and validates schema
        assertEquals("jdbc:postgresql://prod-db:5432/story_gen", url);
        assertEquals("org.postgresql.Driver", driver);
        assertEquals("prod_user", username);
        assertEquals("prod_secret", password);
        assertFalse(Boolean.TRUE.equals(showSql));
        assertEquals("validate", ddlAuto);
    }

    private MockEnvironment loadYaml(String resourcePath) throws IOException {
        MockEnvironment env = new MockEnvironment();
        List<PropertySource<?>> sources = yamlLoader.load(resourcePath, new ClassPathResource(resourcePath));
        sources.forEach(source -> env.getPropertySources().addLast(source));
        return env;
    }
}
