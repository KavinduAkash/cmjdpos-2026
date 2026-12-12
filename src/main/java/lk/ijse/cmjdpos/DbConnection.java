package lk.ijse.cmjdpos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    final String DB_URL = "jdbc:mysql://localhost:3306/cmjdpos";
    final String DB_USERNAME = "root";
    final String DB_PASSWORD = "ijse";
    
    private DbConnection() {
    }
    
    public static DbConnection getInstance() {
        DbConnection dbc = new DbConnection();
        return dbc;
    }
    
    public Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        return connection;
    }
}