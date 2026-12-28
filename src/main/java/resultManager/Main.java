package resultManager;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        try (Connection connection = DBConnection.getConnection()) {
            System.out.println("Connected");
        } catch (SQLException e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }
}