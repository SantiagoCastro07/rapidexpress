package com.rapidexpress.servicios;

import com.rapidexpress.dao.VehiculoDAO;
import com.rapidexpress.dao.MantenimientoDAO;
import com.rapidexpress.dao.AuditoriaDAO;
import com.rapidexpress.modelos.Vehiculo;
import com.rapidexpress.modelos.Mantenimiento;

import java.sql.SQLException;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;

public class VehiculoServicio {

    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final MantenimientoDAO mantenimientoDAO = new MantenimientoDAO();
    private final AuditoriaDAO auditoriaDAO = new AuditoriaDAO();

    // Registrar nuevo vehículo
    public Vehiculo registrarVehiculo(String placa, String marca, String modelo, int anio, int capacidad) throws SQLException {
        Vehiculo v = new Vehiculo(placa, marca, modelo, anio, capacidad);
        Vehiculo creado = vehiculoDAO.crear(v);
        
        // Auditoría
        auditoriaDAO.registrar(
            "CREAR_VEHICULO",
            "VEHICULO",
            creado.getId(),
            String.format("Vehículo creado: %s - %s %s (%d)", placa, marca, modelo, anio)
        );
        
        return creado;
    }

    // Actualizar vehículo
    public void actualizarVehiculo(Vehiculo v) throws SQLException {
        vehiculoDAO.actualizar(v);
        
        // Auditoría
        auditoriaDAO.registrar(
            "ACTUALIZAR_VEHICULO",
            "VEHICULO",
            v.getId(),
            String.format("Vehículo actualizado: %s", v.getPlaca())
        );
    }

    // Cambiar estado del vehículo
    public void cambiarEstado(int vehiculoId, String nuevoEstado) throws SQLException {
        Vehiculo v = vehiculoDAO.buscarPorId(vehiculoId);
        if (v == null) throw new IllegalArgumentException("Vehículo no encontrado");
        
        String estadoAnterior = v.getEstado();
        vehiculoDAO.actualizarEstado(vehiculoId, nuevoEstado);
        
        // Auditoría
        auditoriaDAO.registrar(
            "CAMBIO_ESTADO_VEHICULO",
            "VEHICULO",
            vehiculoId,
            String.format("Estado cambiado de '%s' a '%s'", estadoAnterior, nuevoEstado)
        );
    }

    // Registrar mantenimiento
    public Mantenimiento registrarMantenimiento(int vehiculoId, LocalDate fecha, String descripcion, BigDecimal costo) throws SQLException {
        Vehiculo v = vehiculoDAO.buscarPorId(vehiculoId);
        if (v == null) throw new IllegalArgumentException("Vehículo no encontrado");
        
        // Cambiar estado del vehículo a "En Mantenimiento"
        vehiculoDAO.actualizarEstado(vehiculoId, "En Mantenimiento");
        
        Mantenimiento m = new Mantenimiento(vehiculoId, fecha, descripcion, costo);
        Mantenimiento creado = mantenimientoDAO.crear(m);
        
        // Auditoría
        auditoriaDAO.registrar(
            "REGISTRAR_MANTENIMIENTO",
            "MANTENIMIENTO",
            creado.getId(),
            String.format("Mantenimiento registrado para vehículo ID:%d - %s", vehiculoId, descripcion)
        );
        
        return creado;
    }

    // Listar vehículos disponibles
    public List<Vehiculo> listarDisponibles() throws SQLException {
        return vehiculoDAO.listarPorEstado("Disponible");
    }

    // Consultar historial de mantenimientos
    public List<Mantenimiento> consultarHistorialMantenimiento(int vehiculoId) throws SQLException {
        return mantenimientoDAO.listarPorVehiculo(vehiculoId);
    }

    public Vehiculo buscarPorId(int id) throws SQLException {
        return vehiculoDAO.buscarPorId(id);
    }

    public List<Vehiculo> listarTodos() throws SQLException {
        return vehiculoDAO.listarTodos();
    }
}