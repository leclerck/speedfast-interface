package com.speedfast.gui.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.speedfast.gui.bd.ConexionDB;
import com.speedfast.gui.model.Repartidor;

/**
 * Acceso a datos para la entidad Repartidor (tabla repartidor).
 */
public class RepartidorDAO {

    /**
     * Inserta un nuevo repartidor en la base de datos.
     *
     * @param repartidor el repartidor a insertar
     * @throws SQLException si falla la operación
     */
    public void insertarRepartidor(Repartidor repartidor) throws SQLException {
        String sql = "INSERT INTO repartidor (nombre) VALUES (?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, repartidor.getNombre());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar el repartidor", e);
        }
    }

    /**
     * Obtiene todos los repartidores de la base de datos.
     *
     * @return lista de repartidores
     * @throws SQLException si falla la consulta
     */
    public List<Repartidor> listarTodos() throws SQLException {
        String sql = "SELECT id, nombre FROM repartidor";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            List<Repartidor> repartidores = new ArrayList<>();
            while (rs.next()) {
                repartidores.add(new Repartidor(rs.getInt("id"), rs.getString("nombre")));
            }
            return repartidores;
        }
    }

    /**
     * Actualiza un repartidor existente por su id.
     *
     * @param repartidor el repartidor con los datos actualizados
     * @throws SQLException si falla la operación
     */
    public void actualizarRepartidor(Repartidor repartidor) throws SQLException {
        String sql = "UPDATE repartidor SET nombre = ? WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, repartidor.getNombre());
            stmt.setInt(2, repartidor.getIdRepartidor());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el repartidor", e);
        }
    }

    /**
     * Elimina un repartidor de la base de datos.
     *
     * @param repartidor el repartidor a eliminar (se usa su id)
     * @throws SQLException si falla la operación
     */
    public void eliminarRepartidor(Repartidor repartidor) throws SQLException {
        String sql = "DELETE FROM repartidor WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, repartidor.getIdRepartidor());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el repartidor", e);
        }
    }
}
