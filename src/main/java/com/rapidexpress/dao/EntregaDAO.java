package com.rapidexpress.dao;

import com.rapidexpress.modelos.Entrega;
import com.rapidexpress.database.Conexion;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EntregaDAO {

    public Entrega crear(Entrega e) throws SQLException {
        String sql = "INSERT INTO entregas (ruta_id, paquete_id, estado, fecha_entrega) VALUES (?,?,?,?)";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, e.getRutaId());
            ps.setInt(2, e.getPaqueteId());
            ps.setString(3, e.getEstado());
            if (e.getFechaEntrega() != null) {
                ps.setTimestamp(4, Timestamp.valueOf(e.getFechaEntrega()));
            } else {
                ps.setNull(4, Types.TIMESTAMP);
            }
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) e.setId(rs.getInt(1));
            }
        }
        return e;
    }

    public Entrega buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM entregas WHERE id = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearEntrega(rs);
                }
            }
        }
        return null;
    }

    public List<Entrega> listarPorRuta(int rutaId) throws SQLException {
        String sql = "SELECT * FROM entregas WHERE ruta_id = ?";
        List<Entrega> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, rutaId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearEntrega(rs));
                }
            }
        }
        return lista;
    }

    public List<Entrega> listarPorPaquete(int paqueteId) throws SQLException {
        String sql = "SELECT * FROM entregas WHERE paquete_id = ?";
        List<Entrega> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, paqueteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearEntrega(rs));
                }
            }
        }
        return lista;
    }

    public void actualizarEstado(int entregaId, String estado) throws SQLException {
        String sql = "UPDATE entregas SET estado = ?, fecha_entrega = ? WHERE id = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, estado);
            
            // Si el estado es "Entregado" o "Devuelto", registrar la fecha
            if ("Entregado".equals(estado) || "Devuelto".equals(estado)) {
                ps.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            } else {
                ps.setNull(2, Types.TIMESTAMP);
            }
            
            ps.setInt(3, entregaId);
            ps.executeUpdate();
        }
    }

    public List<Entrega> listarEntregadasPorConductorYFecha(int conductorId, Date fechaInicio, Date fechaFin) throws SQLException {
        String sql = """
            SELECT e.* FROM entregas e
            JOIN rutas r ON e.ruta_id = r.id
            WHERE r.conductor_id = ? 
            AND e.estado = 'Entregado'
            AND e.fecha_entrega BETWEEN ? AND ?
            ORDER BY e.fecha_entrega DESC
        """;
        List<Entrega> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, conductorId);
            ps.setTimestamp(2, new Timestamp(fechaInicio.getTime()));
            ps.setTimestamp(3, new Timestamp(fechaFin.getTime()));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearEntrega(rs));
                }
            }
        }
        return lista;
    }

    private Entrega mapearEntrega(ResultSet rs) throws SQLException {
        Entrega e = new Entrega();
        e.setId(rs.getInt("id"));
        e.setRutaId(rs.getInt("ruta_id"));
        e.setPaqueteId(rs.getInt("paquete_id"));
        e.setEstado(rs.getString("estado"));
        
        Timestamp ts = rs.getTimestamp("fecha_entrega");
        if (ts != null) {
            e.setFechaEntrega(ts.toLocalDateTime());
        }
        
        return e;
    }
}