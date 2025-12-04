package com.rapidexpress.dao;

import com.rapidexpress.modelos.Mantenimiento;
import com.rapidexpress.database.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MantenimientoDAO {

    public Mantenimiento crear(Mantenimiento m) throws SQLException {
        String sql = "INSERT INTO mantenimientos (vehiculo_id, fecha, descripcion, costo) VALUES (?,?,?,?)";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, m.getVehiculoId());
            ps.setDate(2, Date.valueOf(m.getFecha()));
            ps.setString(3, m.getDescripcion());
            ps.setBigDecimal(4, m.getCosto());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) m.setId(rs.getInt(1));
            }
        }
        return m;
    }

    public List<Mantenimiento> listarPorVehiculo(int vehiculoId) throws SQLException {
        String sql = "SELECT * FROM mantenimientos WHERE vehiculo_id = ? ORDER BY fecha DESC";
        List<Mantenimiento> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, vehiculoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Mantenimiento m = new Mantenimiento();
                    m.setId(rs.getInt("id"));
                    m.setVehiculoId(rs.getInt("vehiculo_id"));
                    m.setFecha(rs.getDate("fecha").toLocalDate());
                    m.setDescripcion(rs.getString("descripcion"));
                    m.setCosto(rs.getBigDecimal("costo"));
                    lista.add(m);
                }
            }
        }
        return lista;
    }

    public List<Mantenimiento> listarTodos() throws SQLException {
        String sql = "SELECT * FROM mantenimientos ORDER BY fecha DESC";
        List<Mantenimiento> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                Mantenimiento m = new Mantenimiento();
                m.setId(rs.getInt("id"));
                m.setVehiculoId(rs.getInt("vehiculo_id"));
                m.setFecha(rs.getDate("fecha").toLocalDate());
                m.setDescripcion(rs.getString("descripcion"));
                m.setCosto(rs.getBigDecimal("costo"));
                lista.add(m);
            }
        }
        return lista;
    }
}
