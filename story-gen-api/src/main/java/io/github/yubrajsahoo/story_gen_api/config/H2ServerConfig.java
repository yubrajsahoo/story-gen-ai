package io.github.yubrajsahoo.story_gen_api.config;

import org.h2.tools.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.sql.SQLException;

/**
 * Configuration to start an H2 TCP Server for local development.
 * Allows external SQL clients such as DBeaver to connect to the H2 database.
 */
@Configuration
@Profile("dev")
public class H2ServerConfig {

    /**
     * Starts the H2 TCP server on port 9092.
     *
     * @return the H2 TCP Server instance
     * @throws SQLException if the server fails to start
     */
    @Bean(initMethod = "start", destroyMethod = "stop")
    public Server h2TcpServer() throws SQLException {
        return Server.createTcpServer("-tcp", "-tcpAllowOthers", "-tcpPort", "9092");
    }
}
