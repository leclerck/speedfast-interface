package com.speedfast.gui.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.speedfast.gui.bd.ConexionDB;
import com.speedfast.gui.model.Pedido;

public class PedidoDAO {

    public List<Pedido> listarTodos() throws SQLException {
        try {
        Connection conn = ConexionDB.conectar();
        PreparedStatement stmt = conn.prepareStatement("SELECT id, direccion, tipo, estado FROM pedido");
        ResultSet rs = stmt.executeQuery();
        List<Pedido> pedidos = new ArrayList<>();
        while (rs.next()) {
            pedidos.add(new Pedido(rs.getInt("id"), rs.getString("direccion"), rs.getString("tipo"), rs.getString("estado")));
        }
        rs.close();
        stmt.close();
        conn.close();
        return pedidos;
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los pedidos", e);
        }
    }
    public void insertarPedido(Pedido pedido) throws SQLException {
        try {
        Connection conn = ConexionDB.conectar();
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO pedido (direccion, tipo, estado) VALUES (?, ?, ?)");
        stmt.setString(1, pedido.getDireccion());
        stmt.setString(2, pedido.getTipo());
        stmt.setString(3, "PENDIENTE");
        stmt.executeUpdate();
        stmt.close();
        conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar el pedido", e);
        }
    }
}
