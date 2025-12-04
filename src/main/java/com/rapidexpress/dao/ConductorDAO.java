package com.rapidexpress.dao;

import com.rapidexpress.modelos.Conductor;
import com.rapidexpress.database.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConductorDAO {

    public Conductor crear(Conductor c) throws SQLException {
        String sql = "INSERT INTO conductores (identificacion, nombre, tipo_licencia, numero_contacto, estado) VALUES (?,?,?,?,?)";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getIdentificacion());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getTipoLicencia());
            ps.setString(4, c.getNumeroContacto());
            ps.setString(5, c.getEstado());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) c.setId(rs.getInt(1));
            }
        }
        return c;
    }

    public Conductor buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM conductores WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearConductor(rs);
                }
            }
        }
        return null;
    }

    public List<Conductor> listarTodos() throws SQLException {
        String sql = "SELECT * FROM conductores";
        List<Conductor> lista = new ArrayList<>();
        try (Connection conn = Conexion.conectar();
             Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearConductor(rs));
            }
        }
        return lista;
    }

    public List<Conductor> listarPorEstado(String estado) throws SQLException {
        String sql = "SELECT * FROM conductores WHERE estado = ?";
        List<Conductor> lista = new ArrayList<>();
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estado);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearConductor(rs));
                }
            }
        }
        return lista;
    }

    public void actualizarEstado(int id, String estado) throws SQLException {
        String sql = "UPDATE conductores SET estado = ? WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void actualizar(Conductor c) throws SQLException {
        String sql = "UPDATE conductores SET identificacion=?, nombre=?, tipo_licencia=?, numero_contacto=?, estado=? WHERE id=?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getIdentificacion());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getTipoLicencia());
            ps.setString(4, c.getNumeroContacto());
            ps.setString(5, c.getEstado());
            ps.setInt(6, c.getId());
            ps.executeUpdate();
        }
    }

    private Conductor mapearConductor(ResultSet rs) throws SQLException {
        Conductor c = new Conductor();
        c.setId(rs.getInt("id"));
        c.setIdentificacion(rs.getString("identificacion"));
        c.setNombre(rs.getString("nombre"));
        c.setTipoLicencia(rs.getString("tipo_licencia"));
        c.setNumeroContacto(rs.getString("numero_contacto"));
        c.setEstado(rs.getString("estado"));
        return c;
    }
}