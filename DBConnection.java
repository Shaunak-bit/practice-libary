package libary;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        Properties props = new Properties();

        try (InputStream in = DBConnection.class.getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (in == null) {
                throw new IllegalStateException("db.properties not found in src/main/resources");
            }
            props.load(in);

        } catch (IOException e) {
            throw new IllegalStateException("Could not read db.properties", e);
        }

        String url = props.getProperty("library.url");
        String user = props.getProperty("library.user");
        String password = props.getProperty("library.password");

        if (url == null || user == null || password == null) {
            throw new IllegalStateException(
                    "Missing library.url, library.user or library.password in db.properties");
        }

        return DriverManager.getConnection(url, user, password);
    }
}