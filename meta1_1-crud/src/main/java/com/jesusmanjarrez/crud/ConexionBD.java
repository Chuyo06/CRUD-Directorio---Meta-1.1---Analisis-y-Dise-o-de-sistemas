package com.jesusmanjarrez.crud;

import java.sql.Connection;
import java.sql.SQLException;

public interface ConexionBD {
    Connection getConnection() throws SQLException;
}