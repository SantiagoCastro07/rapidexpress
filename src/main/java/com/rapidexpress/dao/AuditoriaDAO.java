package com.rapidexpress.dao;

import com.rapidexpress.modelos.Auditoria;
import com.rapidexpress.database.Conexion;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class AuditoriaDAO {

    private static final String ARCHIVO_LOG = "auditoria_rapidexpress.log";

    public Auditoria crear(Auditoria a) throws SQLException {
        String sql = "INSERT INTO auditoria (fecha_hora, operacion, entidad, entidad_id, detalles, usuario) VALUES (?,?,?,?,?,?)";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setTimestamp(1, Timestamp.valueOf(a.getFechaHora()));
            ps.setString(2, a.getOperacion());
            ps.setString(3, a.getEntidad());
            if (a.getEntidadId() != null) {
                ps.setInt(4, a.getEntidadId());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            ps.setString(5, a.getDetalles());
            ps.setString(6, a.getUsuario());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) a.setId(rs.getInt(1));
            }
        }
        return a;
    }

    public void registrar(String operacion, String entidad, Integer entidadId, String detalles) {
        Auditoria a = new Auditoria(operacion, entidad, entidadId, detalles);
        
        try {
            crear(a);
        } catch (SQLException e) {
            System.err.println("Error al registrar auditoría en BD: " + e.getMessage());
        }
        
        escribirEnArchivo(a);
    }

    private void escribirEnArchivo(Auditoria a) {
        try (FileWriter fw = new FileWriter(ARCHIVO_LOG, true);
             PrintWriter pw = new PrintWriter(fw)) {
            
            String linea = String.format("[%s] %s | %s | ID:%s | %s | Usuario:%s",
                a.getFechaHora().toString(),
                a.getOperacion(),
                a.getEntidad(),
                a.getEntidadId() != null ? a.getEntidadId().toString() : "N/A",
                a.getDetalles(),
                a.getUsuario()
            );
            
            pw.println(linea);
            
        } catch (IOException e) {
            System.err.println("Error al escribir en archivo de auditoría: " + e.getMessage());
        }
    }

    public List<Auditoria> listarTodos() throws SQLException {
        String sql = "SELECT * FROM auditoria ORDER BY fecha_hora DESC";
        List<Auditoria> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearAuditoria(rs));
            }
        }
        return lista;
    }

    public List<Auditoria> listarPorEntidad(String entidad) throws SQLException {
        String sql = "SELECT * FROM auditoria WHERE entidad = ? ORDER BY fecha_hora DESC";
        List<Auditoria> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, entidad);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearAuditoria(rs));
                }
            }
        }
        return lista;
    }

    public List<Auditoria> listarPorFecha(LocalDateTime inicio, LocalDateTime fin) throws SQLException {
        String sql = "SELECT * FROM auditoria WHERE fecha_hora BETWEEN ? AND ? ORDER BY fecha_hora DESC";
        List<Auditoria> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(inicio));
            ps.setTimestamp(2, Timestamp.valueOf(fin));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearAuditoria(rs));
                }
            }
        }
        return lista;
    }

    private Auditoria mapearAuditoria(ResultSet rs) throws SQLException {
        Auditoria a = new Auditoria();
        a.setId(rs.getInt("id"));
        a.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
        a.setOperacion(rs.getString("operacion"));
        a.setEntidad(rs.getString("entidad"));
        
        int entidadId = rs.getInt("entidad_id");
        if (!rs.wasNull()) {
            a.setEntidadId(entidadId);
        }
        
        a.setDetalles(rs.getString("detalles"));
        a.setUsuario(rs.getString("usuario"));
        return a;
    }
}