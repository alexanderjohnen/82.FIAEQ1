package templatePrüfung;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQL
{
    private static String connectionString = "jdbc:mysql://localhost:3306/benutzerverwaltung";

    public static Connection getConnection() throws SQLException
    {
        return DriverManager.getConnection(connectionString, "root", "");
    }
}
