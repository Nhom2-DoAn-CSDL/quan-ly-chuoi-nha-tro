
package config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DBConnection {

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();

        try (InputStream input = DBConnection.class.getResourceAsStream(
                "/application.properties")) {

            if (input == null) {
                throw new SQLException("Missing application.properties");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new SQLException("Cannot read application.properties", e);
        }

        String url = properties.getProperty("db.url");

        if (url == null || url.isBlank()) {
            throw new SQLException("Missing db.url");
        }

        String password = System.getenv("SQL_TRUSTSTORE_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new SQLException("Missing SQL_TRUSTSTORE_PASSWORD");
        }

        if (properties.getProperty("db.trustStore", "").isBlank()) throw new SQLException("Missing db.trustStore");
        Properties connectionProperties = new Properties();
        connectionProperties.setProperty(
                "trustStore", properties.getProperty("db.trustStore"));
        connectionProperties.setProperty("trustStoreType", "PKCS12");
        connectionProperties.setProperty("trustStorePassword", password);

        return DriverManager.getConnection(url, connectionProperties);
    }
}
