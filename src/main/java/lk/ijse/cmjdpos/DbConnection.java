package lk.ijse.cmjdpos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    final String DB_URL = "jdbc:mysql://localhost:3306/cmjdpos";
    final String DB_USERNAME = "root";
    final String DB_PASSWORD = "ijse";
    
    private static DbConnection dbConnection;
    
    
    private DbConnection() {
    }
    
    public static DbConnection getInstance() {
        if(dbConnection==null) {
            dbConnection = new DbConnection();
        }
        
        return dbConnection;
    }
    
    public Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        return connection;
    }
}