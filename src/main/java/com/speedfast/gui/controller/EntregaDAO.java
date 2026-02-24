package com.speedfast.gui.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Time;
import java.time.ZoneId;

import com.speedfast.gui.bd.ConexionDB;
import com.speedfast.gui.model.Entrega;

public class EntregaDAO {

    public void guardar(Entrega entrega) throws SQLException {
        try {
        Connection conn = ConexionDB.conectar();
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO entrega (id_pedido, id_repartidor, fecha, hora) VALUES (?, ?, ?, ?)");
        stmt.setInt(1, entrega.getIdPedido());
        stmt.setInt(2, entrega.getIdRepartidor());
        stmt.setTimestamp(3, Timestamp.from(entrega.getFechaEntrega().atZone(ZoneId.systemDefault()).toInstant()));
        stmt.setTime(4, Time.valueOf(entrega.getHoraEntrega()));
        stmt.executeUpdate();
        stmt.close();
        conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar la entrega", e);
        }
    }
}
