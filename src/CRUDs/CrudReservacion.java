/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUDs;

import POJOs.Reservacion;
import examenfinal.SqlConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author carloslara
 */
public class CrudReservacion {
    public List<Reservacion> getAll() {
        List<Reservacion> lista = new ArrayList<>();
        String sql = "SELECT id_reservacion_860, nombre_860, monto_860, estado_860 FROM reservacion_860 WHERE estado_860 = 1";
        try (Connection c = SqlConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public Reservacion getById(int id) {
        String sql = "SELECT id_reservacion_860, nombre_860, monto_860, estado_860 FROM reservacion_860 WHERE id_reservacion_860 = ?";
        try (Connection c = SqlConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public boolean insert(Reservacion e) {
        String sql = "INSERT INTO reservacion_860 (nombre_860, monto_860, estado_860) VALUES (?, ?, 1)";
        try (Connection c = SqlConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getNombre_860());
            ps.setFloat(2, e.getMonto_860());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); return false; }
    }

    public boolean update(Reservacion e) {
        String sql = "UPDATE reservacion_860 SET nombre_860=?, monto_860=? WHERE id_reservacion_860=?";
        try (Connection c = SqlConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getNombre_860());
            ps.setFloat(2, e.getMonto_860());
            ps.setInt(3, e.getId_reservacion_860());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); return false; }
    }

    public boolean delete(int id) {
        String sql = "UPDATE reservacion_860 SET estado_860 = 0 WHERE id_reservacion_860 = ?";
        try (Connection c = SqlConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); return false; }
    }

    private Reservacion mapear(ResultSet rs) throws SQLException {
        return new Reservacion(
            rs.getInt("id_reservacion_860"),
            rs.getString("nombre_860"),
            rs.getFloat("monto_860"),
            rs.getBoolean("estado_860")
        );
    }
}
