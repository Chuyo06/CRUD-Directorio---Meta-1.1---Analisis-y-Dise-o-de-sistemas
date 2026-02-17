package com.jesusmanjarrez.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConexion implements ConexionBD {
    
    private static final String URL = "jdbc:mysql://localhost:3306/directorio";
    private static final String USER = "root"; 
    private static final String PASS = "@Polloloko06";

    @Override
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}