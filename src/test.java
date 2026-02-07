import database.DatabaseConnection;
import java.sql.Connection;

public class test {
    public static void main(String[] args) {
        System.out.println("=== DATABASE CONNECTION TEST ===");

        System.out.println("\n1. Testing DatabaseConnection.getConnection()...");
        Connection connection = DatabaseConnection.getConnection();

        if (connection != null) {
            System.out.println("SUCCESS: Database connection established!");
            System.out.println("   Connection: " + connection);

            try {
                if (!connection.isClosed()) {
                    System.out.println("Connection is open and valid");
                } else {
                    System.out.println("Connection is closed");
                }
            } catch (Exception e) {
                System.out.println(" Error checking connection: " + e.getMessage());
            }

            try {
                DatabaseConnection.closeConnection(connection);
                System.out.println("Connection closed properly");
            } catch (Exception e) {
                System.out.println("Error closing connection: " + e.getMessage());
            }

        } else {
            System.out.println("FAILED: Could not connect to database!");
            System.out.println("Possible issues:");
            System.out.println("1. PostgreSQL not running");
            System.out.println("2. Wrong database URL in DatabaseConnection.java");
            System.out.println("3. Wrong username/password");
            System.out.println("4. Database 'vetclinic' doesn't exist");
        }
        System.out.println("\n=== TEST COMPLETE ===");
    }
}