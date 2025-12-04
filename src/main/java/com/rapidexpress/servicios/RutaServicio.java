package com.rapidexpress.servicios;

import com.rapidexpress.dao.*;
import com.rapidexpress.modelos.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;

public class RutaServicio {

    private final RutaDAO rutaDAO = new RutaDAO();
    private final EntregaDAO entregaDAO = new EntregaDAO();
    private final PaqueteDAO paqueteDAO = new PaqueteDAO();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final ConductorDAO conductorDAO = new ConductorDAO();
    private final AuditoriaDAO auditoriaDAO = new AuditoriaDAO();

    // Crear ruta (hoja de ruta)
    public Ruta crearRuta(int vehiculoId, int conductorId, LocalDate fecha) throws SQLException {
        // Validar que el vehículo existe y está disponible
        Vehiculo v = vehiculoDAO.buscarPorId(vehiculoId);
        if (v == null) throw new IllegalArgumentException("Vehículo no existe");
        if (!"Disponible".equals(v.getEstado())) {
            throw new IllegalArgumentException("Vehículo no está disponible. Estado actual: " + v.getEstado());
        }
        
        // Validar que el conductor existe y está activo
        Conductor c = conductorDAO.buscarPorId(conductorId);
        if (c == null) throw new IllegalArgumentException("Conductor no existe");
        if (!"Activo".equals(c.getEstado())) {
            throw new IllegalArgumentException("Conductor no está activo. Estado actual: " + c.getEstado());
        }
        
        Ruta r = new Ruta(vehiculoId, conductorId, fecha);
        Ruta creada = rutaDAO.crear(r);
        
        // Auditoría
        auditoriaDAO.registrar(
            "CREAR_RUTA",
            "RUTA",
            creada.getId(),
            String.format("Ruta creada - Vehículo ID:%d - Conductor ID:%d - Fecha:%s", 
                vehiculoId, conductorId, fecha.toString())
        );
        
        return creada;
    }

    // Asignar paquetes a la ruta con validación de capacidad
    public void asignarPaquetes(int rutaId, List<Integer> paqueteIds) throws SQLException {
        Ruta r = rutaDAO.buscarPorId(rutaId);
        if (r == null) throw new IllegalArgumentException("Ruta no encontrada");
        
        // Validar que la ruta está en estado "Planificada"
        if (!"Planificada".equals(r.getEstado())) {
            throw new IllegalArgumentException("No se pueden asignar paquetes a una ruta en estado: " + r.getEstado());
        }
        
        // Obtener la capacidad del vehículo
        Vehiculo v = vehiculoDAO.buscarPorId(r.getVehiculoId());
        BigDecimal capacidadMaxima = new BigDecimal(v.getCapacidad());
        BigDecimal pesoTotal = BigDecimal.ZERO;
        
        // Validar que todos los paquetes existen y calcular peso total
        for (Integer pid : paqueteIds) {
            Paquete p = paqueteDAO.buscarPorId(pid);
            if (p == null) {
                throw new IllegalArgumentException("Paquete id " + pid + " no existe");
            }
            if (!"En Bodega".equals(p.getEstado())) {
                throw new IllegalArgumentException("Paquete " + p.getCodigoSeguimiento() + 
                    " no está en bodega. Estado: " + p.getEstado());
            }
            pesoTotal = pesoTotal.add(p.getPeso());
        }
        
        // Validar capacidad del vehículo
        if (pesoTotal.compareTo(capacidadMaxima) > 0) {
            throw new IllegalArgumentException(
                String.format("Capacidad excedida. Peso total: %.2f kg, Capacidad vehículo: %d kg", 
                    pesoTotal, v.getCapacidad())
            );
        }
        
        // Crear entregas y actualizar estado de paquetes
        for (Integer pid : paqueteIds) {
            Entrega e = new Entrega(rutaId, pid, "Pendiente");
            entregaDAO.crear(e);
            paqueteDAO.actualizarEstado(pid, "Asignado a Ruta");
        }
        
        // Auditoría
        auditoriaDAO.registrar(
            "ASIGNAR_PAQUETES",
            "RUTA",
            rutaId,
            String.format("Asignados %d paquetes - Peso total: %.2f kg / %d kg", 
                paqueteIds.size(), pesoTotal, v.getCapacidad())
        );
    }

    // Iniciar ruta
    public void iniciarRuta(int rutaId) throws SQLException {
        Ruta r = rutaDAO.buscarPorId(rutaId);
        if (r == null) throw new IllegalArgumentException("Ruta no encontrada");
        
        if (!"Planificada".equals(r.getEstado())) {
            throw new IllegalArgumentException("Solo se pueden iniciar rutas en estado 'Planificada'");
        }
        
        // Cambiar estado de la ruta
        rutaDAO.actualizarEstado(rutaId, "En Curso");
        
        // Cambiar estado del vehículo y conductor
        vehiculoDAO.actualizarEstado(r.getVehiculoId(), "En Ruta");
        conductorDAO.actualizarEstado(r.getConductorId(), "Activo");
        
        // Cambiar estado de todas las entregas y paquetes a "En Tránsito"
        List<Entrega> entregas = entregaDAO.listarPorRuta(rutaId);
        for (Entrega e : entregas) {
            entregaDAO.actualizarEstado(e.getId(), "En Tránsito");
            paqueteDAO.actualizarEstado(e.getPaqueteId(), "En Tránsito");
        }
        
        // Auditoría
        auditoriaDAO.registrar(
            "INICIAR_RUTA",
            "RUTA",
            rutaId,
            String.format("Ruta iniciada - %d entregas en tránsito", entregas.size())
        );
    }

    // Finalizar ruta
    public void finalizarRuta(int rutaId) throws SQLException {
        Ruta r = rutaDAO.buscarPorId(rutaId);
        if (r == null) throw new IllegalArgumentException("Ruta no encontrada");
        
        if (!"En Curso".equals(r.getEstado())) {
            throw new IllegalArgumentException("Solo se pueden finalizar rutas en estado 'En Curso'");
        }
        
        // Cambiar estado de la ruta
        rutaDAO.actualizarEstado(rutaId, "Finalizada");
        
        // Liberar vehículo y conductor
        vehiculoDAO.actualizarEstado(r.getVehiculoId(), "Disponible");
        conductorDAO.actualizarEstado(r.getConductorId(), "Activo");
        
        // Auditoría
        auditoriaDAO.registrar(
            "FINALIZAR_RUTA",
            "RUTA",
            rutaId,
            "Ruta finalizada - Vehículo y conductor liberados"
        );
    }

    // Actualizar estado de entrega individual
    public void actualizarEstadoEntrega(int entregaId, String nuevoEstado) throws SQLException {
        Entrega e = entregaDAO.buscarPorId(entregaId);
        if (e == null) throw new IllegalArgumentException("Entrega no encontrada");
        
        String estadoAnterior = e.getEstado();
        
        // Actualizar estado de la entrega (esto también actualiza fecha_entrega si es necesario)
        entregaDAO.actualizarEstado(entregaId, nuevoEstado);
        
        // Actualizar estado del paquete correspondiente
        if ("Entregado".equals(nuevoEstado)) {
            paqueteDAO.actualizarEstado(e.getPaqueteId(), "Entregado");
        } else if ("Devuelto".equals(nuevoEstado)) {
            paqueteDAO.actualizarEstado(e.getPaqueteId(), "Devuelto");
        }
        
        // Auditoría
        Paquete p = paqueteDAO.buscarPorId(e.getPaqueteId());
        auditoriaDAO.registrar(
            "ACTUALIZAR_ENTREGA",
            "ENTREGA",
            entregaId,
            String.format("Entrega actualizada de '%s' a '%s' - Paquete: %s", 
                estadoAnterior, nuevoEstado, p.getCodigoSeguimiento())
        );
    }

    public List<Entrega> listarEntregasPorRuta(int rutaId) throws SQLException {
        return entregaDAO.listarPorRuta(rutaId);
    }

    public List<Ruta> listarRutasActivas() throws SQLException {
        return rutaDAO.listarPorEstado("En Curso");
    }

    public List<Ruta> listarTodasLasRutas() throws SQLException {
        return rutaDAO.listarTodos();
    }

    public Ruta buscarPorId(int id) throws SQLException {
        return rutaDAO.buscarPorId(id);
    }
}