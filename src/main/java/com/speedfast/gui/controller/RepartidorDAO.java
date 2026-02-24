package com.speedfast.gui.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.speedfast.gui.bd.ConexionDB;
import com.speedfast.gui.model.Repartidor;

public class RepartidorDAO {

    public List<Repartidor> listarTodos() throws SQLException {
        try {
        Connection conn = ConexionDB.conectar();
            PreparedStatement stmt = conn.prepareStatement("SELECT id, nombre FROM repartidor");
            ResultSet rs = stmt.executeQuery();
            List<Repartidor> repartidores = new ArrayList<>();
            while (rs.next()) {
                repartidores.add(new Repartidor(rs.getInt("id"), rs.getString("nombre")));
            }
            rs.close();
            stmt.close();
            conn.close();
            return repartidores;
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los repartidores", e);
        }
    }
    public void insertarRepartidor(Repartidor repartidor) throws SQLException {
        try {
            Connection conn = ConexionDB.conectar();
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO repartidor (nombre) VALUES (?)");
            stmt.setString(1, repartidor.getNombre());
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar el repartidor", e);
        }
    }
}
