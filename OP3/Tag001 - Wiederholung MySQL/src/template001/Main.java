package template001;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main
{
    static Connection connection = null;

    static void main()
    {
        try
        {
            String connectionString = "jdbc:mysql://localhost:3306/";
            connection = DriverManager.getConnection(connectionString, "root", "");

            System.out.println("Connection established");

            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("SELECT * FROM kunde");
            while(rs.next())
            {
                int kundeID = rs.getInt("Kunde_ID");
                String kundenName = rs.getString("Kunde_name");
                System.out.println(kundeID + " : " + kundenName);
            }


        } catch (Exception ey)
        {
            ey.printStackTrace();

        }
    }
}
