package resultManager;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        Properties props = new Properties();

        try (InputStream input = DBConnection.class.getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (input == null) {
                throw new IllegalStateException("db.properties not found");
            }
            props.load(input);

        } catch (IOException e) {
            throw new IllegalStateException("Could not read db.properties", e);
        }

        return DriverManager.getConnection(
                props.getProperty("results.db.url"),
                props.getProperty("results.db.user"),
                props.getProperty("results.db.password"));
    }
}