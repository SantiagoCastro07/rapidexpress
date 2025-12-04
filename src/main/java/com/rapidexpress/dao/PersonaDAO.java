package com.rapidexpress.dao;

import com.rapidexpress.modelos.Persona;
import com.rapidexpress.database.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {

    public Persona crear(Persona p) throws SQLException {
        String sql = "INSERT INTO personas (nombre, direccion, telefono, email) VALUES (?,?,?,?)";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDireccion());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getEmail());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getInt(1));
            }
        }
        return p;
    }

    public Persona buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM personas WHERE id = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Persona p = new Persona();
                    p.setId(rs.getInt("id"));
                    p.setNombre(rs.getString("nombre"));
                    p.setDireccion(rs.getString("direccion"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setEmail(rs.getString("email"));
                    return p;
                }
            }
        }
        return null;
    }

    public List<Persona> listarTodos() throws SQLException {
        String sql = "SELECT * FROM personas";
        List<Persona> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                Persona p = new Persona();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setDireccion(rs.getString("direccion"));
                p.setTelefono(rs.getString("telefono"));
                p.setEmail(rs.getString("email"));
                lista.add(p);
            }
        }
        return lista;
    }

    public List<Persona> buscarPorNombre(String nombre) throws SQLException {
        String sql = "SELECT * FROM personas WHERE nombre LIKE ?";
        List<Persona> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Persona p = new Persona();
                    p.setId(rs.getInt("id"));
                    p.setNombre(rs.getString("nombre"));
                    p.setDireccion(rs.getString("direccion"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setEmail(rs.getString("email"));
                    lista.add(p);
                }
            }
        }
        return lista;
    }
}