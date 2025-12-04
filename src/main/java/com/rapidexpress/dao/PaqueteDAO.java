package com.rapidexpress.dao;

import com.rapidexpress.modelos.Paquete;
import com.rapidexpress.database.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaqueteDAO {

    public Paquete crear(Paquete p) throws SQLException {
        String sql = "INSERT INTO paquetes (codigo_seguimiento, descripcion, peso, dimensiones, direccion_origen, direccion_destino, remitente_id, destinatario_id, estado) VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getCodigoSeguimiento());
            ps.setString(2, p.getDescripcion());
            ps.setBigDecimal(3, p.getPeso());
            ps.setString(4, p.getDimensiones());
            ps.setString(5, p.getDireccionOrigen());
            ps.setString(6, p.getDireccionDestino());
            ps.setInt(7, p.getRemitenteId());
            ps.setInt(8, p.getDestinatarioId());
            ps.setString(9, p.getEstado());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getInt(1));
            }
        }
        return p;
    }

    public Paquete buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM paquetes WHERE id = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearPaquete(rs);
                }
            }
        }
        return null;
    }

    public Paquete buscarPorCodigo(String codigo) throws SQLException {
        String sql = "SELECT * FROM paquetes WHERE codigo_seguimiento = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearPaquete(rs);
                }
            }
        }
        return null;
    }

    public List<Paquete> listarTodos() throws SQLException {
        String sql = "SELECT * FROM paquetes";
        List<Paquete> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearPaquete(rs));
            }
        }
        return lista;
    }

    public List<Paquete> listarPorEstado(String estado) throws SQLException {
        String sql = "SELECT * FROM paquetes WHERE estado = ?";
        List<Paquete> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, estado);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPaquete(rs));
                }
            }
        }
        return lista;
    }

    public void actualizarEstado(int id, String estado) throws SQLException {
        String sql = "UPDATE paquetes SET estado = ? WHERE id = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    private Paquete mapearPaquete(ResultSet rs) throws SQLException {
        Paquete p = new Paquete();
        p.setId(rs.getInt("id"));
        p.setCodigoSeguimiento(rs.getString("codigo_seguimiento"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setPeso(rs.getBigDecimal("peso"));
        p.setDimensiones(rs.getString("dimensiones"));
        p.setDireccionOrigen(rs.getString("direccion_origen"));
        p.setDireccionDestino(rs.getString("direccion_destino"));
        p.setRemitenteId(rs.getInt("remitente_id"));
        p.setDestinatarioId(rs.getInt("destinatario_id"));
        p.setEstado(rs.getString("estado"));
        return p;
    }
}