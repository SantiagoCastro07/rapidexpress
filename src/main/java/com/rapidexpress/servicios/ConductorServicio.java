package com.rapidexpress.servicios;

import com.rapidexpress.dao.ConductorDAO;
import com.rapidexpress.dao.AuditoriaDAO;
import com.rapidexpress.modelos.Conductor;

import java.sql.SQLException;
import java.util.List;

public class ConductorServicio {

    private final ConductorDAO conductorDAO = new ConductorDAO();
    private final AuditoriaDAO auditoriaDAO = new AuditoriaDAO();

    // Registrar nuevo conductor
    public Conductor registrarConductor(String identificacion, String nombre, String tipoLicencia, String numeroContacto) throws SQLException {
        Conductor c = new Conductor(identificacion, nombre, tipoLicencia, numeroContacto);
        Conductor creado = conductorDAO.crear(c);
        
        // Auditoría
        auditoriaDAO.registrar(
            "CREAR_CONDUCTOR",
            "CONDUCTOR",
            creado.getId(),
            String.format("Conductor creado: %s - %s", identificacion, nombre)
        );
        
        return creado;
    }

    // Actualizar conductor
    public void actualizarConductor(Conductor c) throws SQLException {
        conductorDAO.actualizar(c);
        
        // Auditoría
        auditoriaDAO.registrar(
            "ACTUALIZAR_CONDUCTOR",
            "CONDUCTOR",
            c.getId(),
            String.format("Conductor actualizado: %s", c.getNombre())
        );
    }

    // Cambiar estado del conductor
    public void cambiarEstado(int conductorId, String nuevoEstado) throws SQLException {
        Conductor c = conductorDAO.buscarPorId(conductorId);
        if (c == null) throw new IllegalArgumentException("Conductor no encontrado");
        
        String estadoAnterior = c.getEstado();
        conductorDAO.actualizarEstado(conductorId, nuevoEstado);
        
        // Auditoría
        auditoriaDAO.registrar(
            "CAMBIO_ESTADO_CONDUCTOR",
            "CONDUCTOR",
            conductorId,
            String.format("Estado cambiado de '%s' a '%s'", estadoAnterior, nuevoEstado)
        );
    }

    // Listar conductores activos
    public List<Conductor> listarActivos() throws SQLException {
        return conductorDAO.listarPorEstado("Activo");
    }

    public Conductor buscarPorId(int id) throws SQLException {
        return conductorDAO.buscarPorId(id);
    }

    public List<Conductor> listarTodos() throws SQLException {
        return conductorDAO.listarTodos();
    }
}