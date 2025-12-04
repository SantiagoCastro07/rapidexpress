package com.rapidexpress.dao;

import com.rapidexpress.modelos.Vehiculo;
import com.rapidexpress.database.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    public Vehiculo crear(Vehiculo v) throws SQLException {
        String sql = "INSERT INTO vehiculos (placa, marca, modelo, anio, capacidad, estado) VALUES (?,?,?,?,?,?)";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, v.getPlaca());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setInt(4, v.getAnio());
            ps.setInt(5, v.getCapacidad());
            ps.setString(6, v.getEstado());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) v.setId(rs.getInt(1));
            }
        }
        return v;
    }

    public Vehiculo buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM vehiculos WHERE id = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearVehiculo(rs);
                }
            }
        }
        return null;
    }

    public List<Vehiculo> listarTodos() throws SQLException {
        String sql = "SELECT * FROM vehiculos";
        List<Vehiculo> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearVehiculo(rs));
            }
        }
        return lista;
    }

    public List<Vehiculo> listarPorEstado(String estado) throws SQLException {
        String sql = "SELECT * FROM vehiculos WHERE estado = ?";
        List<Vehiculo> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, estado);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearVehiculo(rs));
                }
            }
        }
        return lista;
    }

    public void actualizarEstado(int id, String estado) throws SQLException {
        String sql = "UPDATE vehiculos SET estado = ? WHERE id = ?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void actualizar(Vehiculo v) throws SQLException {
        String sql = "UPDATE vehiculos SET placa=?, marca=?, modelo=?, anio=?, capacidad=?, estado=? WHERE id=?";
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, v.getPlaca());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setInt(4, v.getAnio());
            ps.setInt(5, v.getCapacidad());
            ps.setString(6, v.getEstado());
            ps.setInt(7, v.getId());
            ps.executeUpdate();
        }
    }

    private Vehiculo mapearVehiculo(ResultSet rs) throws SQLException {
        Vehiculo v = new Vehiculo();
        v.setId(rs.getInt("id"));
        v.setPlaca(rs.getString("placa"));
        v.setMarca(rs.getString("marca"));
        v.setModelo(rs.getString("modelo"));
        v.setAnio(rs.getInt("anio"));
        v.setCapacidad(rs.getInt("capacidad"));
        v.setEstado(rs.getString("estado"));
        return v;
    }
}