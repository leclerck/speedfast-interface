package com.speedfast.gui.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String url = "jdbc:mysql://localhost:3306/speedfast";
    private static final String user = "root";
    private static final String password = "root";

    public static Connection conectar() throws SQLException {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new SQLException("Error al conectar a la base de datos", e);
        }
    }

}
