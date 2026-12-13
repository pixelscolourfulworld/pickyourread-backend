package de.htw_berlin.pickyourread.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import de.htw_berlin.pickyourread.utils.DbCred;

public class DatabaseHandler implements AutoCloseable {
    
    private Connection connection;

    public void establishConnection() {

        try {
            connection = DriverManager.getConnection(DbCred.url, DbCred.user, DbCred.password);
        } catch (Exception e) {
            connection = null;
            System.out.println("Establishing connection failed with "+e.getClass()+"-Message: "+e.getMessage());
        }
        
    }

    public Connection useConnection() throws SQLException {
        if (connection != null) {
            return connection;
        } else throw new SQLException("No Database Connection established.");
    }

    @Override
    public void close() throws Exception {
        connection.close();
    }

}
