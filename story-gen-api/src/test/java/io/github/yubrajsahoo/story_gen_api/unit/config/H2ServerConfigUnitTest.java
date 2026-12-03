package io.github.yubrajsahoo.story_gen_api.unit.config;

import io.github.yubrajsahoo.story_gen_api.annotation.UnitTest;
import io.github.yubrajsahoo.story_gen_api.config.H2ServerConfig;
import org.h2.tools.Server;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@UnitTest
@DisplayName("Unit: H2 Server Configuration")
class H2ServerConfigUnitTest {

    @Test
    @DisplayName("Should Create H2 TCP Server Bean On Port 9092")
    void h2TcpServer_devProfile_createsServerOnPort9092() throws SQLException {
        // Arrange: instantiate H2ServerConfig directly without external side effects
        H2ServerConfig config = new H2ServerConfig();

        // Act: create the H2 TCP Server bean
        Server server = config.h2TcpServer();

        // Assert: server is created and configured for TCP port 9092
        assertNotNull(server);
        assertEquals(9092, server.getPort());
    }
}
