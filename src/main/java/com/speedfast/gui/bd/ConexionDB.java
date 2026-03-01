package com.speedfast.gui.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestión de conexiones a la base de datos MySQL.
 */
public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/speedfast";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    /**
     * Establece y devuelve una conexión a la base de datos.
     *
     * @return conexión activa a MySQL
     * @throws SQLException si falla la conexión
     */
    public static Connection conectar() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new SQLException("Error al conectar a la base de datos", e);
        }
    }

}
