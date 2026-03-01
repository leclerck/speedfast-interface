package com.speedfast.gui.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.speedfast.gui.bd.ConexionDB;
import com.speedfast.gui.model.Pedido;

/**
 * Acceso a datos para la entidad Pedido (tabla pedido).
 */
public class PedidoDAO {

    /**
     * Inserta un nuevo pedido en la base de datos.
     *
     * @param pedido el pedido a insertar (id ignorado)
     * @throws SQLException si falla la operación
     */
    public void insertarPedido(Pedido pedido) throws SQLException {
        String sql = "INSERT INTO pedido (direccion, tipo, estado) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, pedido.getDireccion());
            stmt.setString(2, pedido.getTipo());
            stmt.setString(3, pedido.getEstado());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar el pedido", e);
        }
    }

    /**
     * Obtiene todos los pedidos de la base de datos.
     *
     * @return lista de pedidos
     * @throws SQLException si falla la consulta
     */
    public List<Pedido> listarTodos() throws SQLException {
        String sql = "SELECT id, direccion, tipo, estado FROM pedido";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            List<Pedido> pedidos = new ArrayList<>();
            while (rs.next()) {
                pedidos.add(new Pedido(rs.getInt("id"), rs.getString("direccion"), rs.getString("tipo"),
                        rs.getString("estado")));
            }
            return pedidos;
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los pedidos", e);
        }
    }

    /**
     * Actualiza un pedido existente por su id.
     *
     * @param pedido el pedido con los datos actualizados
     * @throws SQLException si falla la operación
     */
    public void actualizarPedido(Pedido pedido) throws SQLException {
        String sql = "UPDATE pedido SET direccion = ?, tipo = ?, estado = ? WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, pedido.getDireccion());
            stmt.setString(2, pedido.getTipo());
            stmt.setString(3, pedido.getEstado());
            stmt.setInt(4, pedido.getIdPedido());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el pedido", e);
        }
    }

    /**
     * Elimina un pedido de la base de datos.
     *
     * @param pedido el pedido a eliminar (se usa su id)
     * @throws SQLException si falla la operación
     */
    public void eliminarPedido(Pedido pedido) throws SQLException {
        String sql = "DELETE FROM pedido WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, pedido.getIdPedido());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el pedido", e);
        }
    }
}
