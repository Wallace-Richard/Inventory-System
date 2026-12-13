package inventory.system.util.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionFactory
{
    public static Connection getConnection()
    {
        String url = "jdbc:sqlite:data/inventory.db";
        try {
            Connection connection = DriverManager.getConnection(url);
            try (Statement statement = connection.createStatement()) {
                statement.execute("PRAGMA foreign_keys = ON;");
            }
            return connection;
        }
        catch (SQLException e) {
            throw new RuntimeException("Database connection failure!", e);
        }
    }
}
