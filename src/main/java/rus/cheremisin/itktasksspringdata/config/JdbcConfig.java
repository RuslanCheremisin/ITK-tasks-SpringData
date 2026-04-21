package rus.cheremisin.itktasksspringdata.config;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import rus.cheremisin.itktasksspringdata.exception.DBConnectionFailureException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Configuration
@FieldDefaults(level = AccessLevel.PRIVATE)
public class JdbcConfig {
    @Value("${spring.datasource.url}")
    String url;
    @Value("${spring.datasource.username}")
    String user;
    @Value("${spring.datasource.password}")
    String password;

    @Bean
    public Connection getConnection() {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new DBConnectionFailureException("Failed attempt to connect to DB!");
        }
        return connection;
    }
}
