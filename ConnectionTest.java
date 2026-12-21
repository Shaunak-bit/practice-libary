package libary;

import java.sql.Connection;

public class ConnectionTest {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("Connected: " + !conn.isClosed());
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}