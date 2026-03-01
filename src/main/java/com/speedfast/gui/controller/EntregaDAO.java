package com.speedfast.gui.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.speedfast.gui.bd.ConexionDB;
import com.speedfast.gui.model.Entrega;

/**
 * Acceso a datos para la entidad Entrega (tabla entrega).
 */
public class EntregaDAO {

    /**
     * Inserta una nueva entrega en la base de datos.
     *
     * @param entrega la entrega a insertar
     * @throws SQLException si falla la operación
     */
    public void insertarEntrega(Entrega entrega) throws SQLException {
        String sql = "INSERT INTO entrega (id_pedido, id_repartidor, fecha, hora) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, entrega.getIdPedido());
            stmt.setInt(2, entrega.getIdRepartidor());
            stmt.setDate(3, entrega.getFechaEntrega());
            stmt.setTime(4, entrega.getHoraEntrega());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar la entrega", e);
        }
    }

    /**
     * Obtiene todas las entregas de la base de datos.
     *
     * @return lista de entregas
     * @throws SQLException si falla la consulta
     */
    public List<Entrega> listarTodas() throws SQLException {
        String sql = "SELECT id, id_pedido, id_repartidor, fecha, hora FROM entrega";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            List<Entrega> entregas = new ArrayList<>();
            while (rs.next()) {
                entregas.add(new Entrega(rs.getInt("id"), rs.getInt("id_pedido"), rs.getInt("id_repartidor"),
                        rs.getDate("fecha"), rs.getTime("hora")));
            }
            return entregas;
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar las entregas", e);
        }
    }

    /**
     * Actualiza una entrega existente por su id.
     *
     * @param entrega la entrega con los datos actualizados
     * @throws SQLException si falla la operación
     */
    public void actualizarEntrega(Entrega entrega) throws SQLException {
        String sql = "UPDATE entrega SET id_pedido = ?, id_repartidor = ?, fecha = ?, hora = ? WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, entrega.getIdPedido());
            stmt.setInt(2, entrega.getIdRepartidor());
            stmt.setDate(3, entrega.getFechaEntrega());
            stmt.setTime(4, entrega.getHoraEntrega());
            stmt.setInt(5, entrega.getIdEntrega());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar la entrega", e);
        }
    }

    /**
     * Elimina una entrega de la base de datos.
     *
     * @param entrega la entrega a eliminar (se usa su id)
     * @throws SQLException si falla la operación
     */
    public void eliminarEntrega(Entrega entrega) throws SQLException {
        String sql = "DELETE FROM entrega WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, entrega.getIdEntrega());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar la entrega", e);
        }
    }

    /**
     * Verifica si existe alguna entrega que referencia al pedido dado.
     * Útil para evitar eliminar un pedido que está en uso.
     *
     * @param idPedido id del pedido a verificar
     * @return true si hay al menos una entrega con ese pedido
     * @throws SQLException si falla la consulta
     */
    public boolean existeEntregaConPedido(int idPedido) throws SQLException {
        String sql = "SELECT COUNT(*) FROM entrega WHERE id_pedido = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPedido);
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al verificar referencias de pedido", e);
        }
    }

    /**
     * Verifica si existe alguna entrega que referencia al repartidor dado.
     * Útil para evitar eliminar un repartidor que está en uso.
     *
     * @param idRepartidor id del repartidor a verificar
     * @return true si hay al menos una entrega con ese repartidor
     * @throws SQLException si falla la consulta
     */
    public boolean existeEntregaConRepartidor(int idRepartidor) throws SQLException {
        String sql = "SELECT COUNT(*) FROM entrega WHERE id_repartidor = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idRepartidor);
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al verificar referencias de repartidor", e);
        }
    }
}
