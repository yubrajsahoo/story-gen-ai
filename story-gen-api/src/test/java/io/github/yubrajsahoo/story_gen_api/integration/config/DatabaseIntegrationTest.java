package io.github.yubrajsahoo.story_gen_api.integration.config;

import io.github.yubrajsahoo.story_gen_api.annotation.IntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@IntegrationTest
@DisplayName("Integration: Database Wiring And Connectivity")
class DatabaseIntegrationTest {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private Environment environment;

    @Test
    @DisplayName("Should Connect To Real Integration DataSource Without Mocks")
    void dataSource_integrationProfile_executesQuerySuccessfully() throws SQLException {
        // Arrange: verify integration profile is active and real DataSource is wired
        assertTrue(Arrays.asList(environment.getActiveProfiles()).contains("integration"));
        assertNotNull(dataSource);

        // Act: open a real JDBC connection and execute SELECT 1
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT 1");
             ResultSet resultSet = statement.executeQuery()) {

            // Assert: connection is open and query returns 1
            assertFalse(connection.isClosed());
            assertTrue(resultSet.next());
            assertEquals(1, resultSet.getInt(1));
        }
    }
}
