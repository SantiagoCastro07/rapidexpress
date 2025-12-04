package com.rapidexpress.dao;

import com.rapidexpress.modelos.Ruta;
import com.rapidexpress.database.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RutaDAO {

    public Ruta crear(Ruta r) throws SQLException {
        String sql = "INSERT INTO rutas (vehiculo_id, conductor_id, fecha, estado) VALUES (?,?,?,?)";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getVehiculoId());
            ps.setInt(2, r.getConductorId());
            ps.setDate(3, Date.valueOf(r.getFecha()));
            ps.setString(4, r.getEstado());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) r.setId(rs.getInt(1));
            }
        }
        return r;
    }

    public Ruta buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM rutas WHERE id = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearRuta(rs);
                }
            }
        }
        return null;
    }

    public List<Ruta> listarTodos() throws SQLException {
        String sql = "SELECT * FROM rutas ORDER BY fecha DESC";
        List<Ruta> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearRuta(rs));
            }
        }
        return lista;
    }

    public List<Ruta> listarPorEstado(String estado) throws SQLException {
        String sql = "SELECT * FROM rutas WHERE estado = ? ORDER BY fecha DESC";
        List<Ruta> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, estado);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearRuta(rs));
                }
            }
        }
        return lista;
    }

    public List<Ruta> listarPorConductor(int conductorId) throws SQLException {
        String sql = "SELECT * FROM rutas WHERE conductor_id = ? ORDER BY fecha DESC";
        List<Ruta> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, conductorId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearRuta(rs));
                }
            }
        }
        return lista;
    }

    public List<Ruta> listarPorVehiculo(int vehiculoId) throws SQLException {
        String sql = "SELECT * FROM rutas WHERE vehiculo_id = ? ORDER BY fecha DESC";
        List<Ruta> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, vehiculoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearRuta(rs));
                }
            }
        }
        return lista;
    }

    public List<Ruta> listarPorConductorYFecha(int conductorId, Date fechaInicio, Date fechaFin) throws SQLException {
        String sql = "SELECT * FROM rutas WHERE conductor_id = ? AND fecha BETWEEN ? AND ? ORDER BY fecha DESC";
        List<Ruta> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, conductorId);
            ps.setDate(2, fechaInicio);
            ps.setDate(3, fechaFin);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearRuta(rs));
                }
            }
        }
        return lista;
    }

    public void actualizarEstado(int id, String estado) throws SQLException {
        String sql = "UPDATE rutas SET estado = ? WHERE id = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    private Ruta mapearRuta(ResultSet rs) throws SQLException {
        Ruta r = new Ruta();
        r.setId(rs.getInt("id"));
        r.setVehiculoId(rs.getInt("vehiculo_id"));
        r.setConductorId(rs.getInt("conductor_id"));
        r.setFecha(rs.getDate("fecha").toLocalDate());
        r.setEstado(rs.getString("estado"));
        return r;
    }
}