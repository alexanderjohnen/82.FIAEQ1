package template003;

import com.mysql.cj.jdbc.MysqlDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class MySQL
{
    private static final MysqlDataSource dataSource = new MysqlDataSource();

    private static final String connectionString = "jdbc:mysql://127.0.0.1:3306/onlineshop";

    static
    {
        dataSource.setUser("root");
        dataSource.setPassword("");
        dataSource.setUrl(connectionString);
    }

    public static Connection getConnection() throws SQLException
    {
        return dataSource.getConnection();
    }
}
