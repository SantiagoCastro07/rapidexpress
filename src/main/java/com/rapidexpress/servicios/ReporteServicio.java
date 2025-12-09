package com.rapidexpress.servicios;

import com.rapidexpress.dao.*;
import com.rapidexpress.modelos.*;

import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ReporteServicio {

    private final EntregaDAO entregaDAO = new EntregaDAO();
    private final RutaDAO rutaDAO = new RutaDAO();
    private final PaqueteDAO paqueteDAO = new PaqueteDAO();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final ConductorDAO conductorDAO = new ConductorDAO();
    private final MantenimientoDAO mantenimientoDAO = new MantenimientoDAO();
    private final AuditoriaDAO auditoriaDAO = new AuditoriaDAO();

    // Reporte: Entregas realizadas por un conductor en un rango de fechas
    public void reporteEntregasPorConductor(int conductorId, LocalDate fechaInicio, LocalDate fechaFin) throws SQLException {
        Conductor conductor = conductorDAO.buscarPorId(conductorId);
        if (conductor == null) throw new IllegalArgumentException("Conductor no encontrado");

        Date inicio = Date.valueOf(fechaInicio);
        Date fin = Date.valueOf(fechaFin.plusDays(1)); // Incluir el día completo

        List<Entrega> entregas = entregaDAO.listarEntregadasPorConductorYFecha(conductorId, inicio, fin);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║        REPORTE DE ENTREGAS POR CONDUCTOR                       ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println("Conductor: " + conductor.getNombre() + " (" + conductor.getIdentificacion() + ")");
        System.out.println("Período: " + fechaInicio + " al " + fechaFin);
        System.out.println("Total de entregas: " + entregas.size());
        System.out.println("----------------------------------------------------------------");

        if (entregas.isEmpty()) {
            System.out.println("No hay entregas registradas en este período.");
        } else {
            System.out.printf("%-5s %-15s %-20s %-20s%n", "ID", "Paquete", "Estado", "Fecha Entrega");
            System.out.println("----------------------------------------------------------------");
            for (Entrega e : entregas) {
                Paquete p = paqueteDAO.buscarPorId(e.getPaqueteId());
                System.out.printf("%-5d %-15s %-20s %-20s%n",
                    e.getId(),
                    p.getCodigoSeguimiento(),
                    e.getEstado(),
                    e.getFechaEntrega() != null ? e.getFechaEntrega().toString() : "N/A"
                );
            }
        }
        System.out.println("================================================================\n");

        // Registrar en auditoría
        auditoriaDAO.registrar(
            "GENERAR_REPORTE",
            "REPORTE",
            null,
            String.format("Reporte de entregas - Conductor ID:%d - Entregas: %d", conductorId, entregas.size())
        );
    }

    // Reporte: Historial de rutas de un vehículo
    public void reporteHistorialRutasVehiculo(int vehiculoId) throws SQLException {
        Vehiculo vehiculo = vehiculoDAO.buscarPorId(vehiculoId);
        if (vehiculo == null) throw new IllegalArgumentException("Vehículo no encontrado");

        List<Ruta> rutas = rutaDAO.listarPorVehiculo(vehiculoId);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║        HISTORIAL DE RUTAS DEL VEHÍCULO                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println("Vehículo: " + vehiculo.getPlaca() + " - " + vehiculo.getMarca() + " " + vehiculo.getModelo());
        System.out.println("Total de rutas: " + rutas.size());
        System.out.println("----------------------------------------------------------------");

        if (rutas.isEmpty()) {
            System.out.println("No hay rutas registradas para este vehículo.");
        } else {
            System.out.printf("%-5s %-12s %-15s %-15s%n", "ID", "Fecha", "Conductor ID", "Estado");
            System.out.println("----------------------------------------------------------------");
            for (Ruta r : rutas) {
                Conductor c = conductorDAO.buscarPorId(r.getConductorId());
                System.out.printf("%-5d %-12s %-15s %-15s%n",
                    r.getId(),
                    r.getFecha().toString(),
                    c.getNombre(),
                    r.getEstado()
                );
            }
        }
        System.out.println("================================================================\n");

        // Registrar en auditoría
        auditoriaDAO.registrar(
            "GENERAR_REPORTE",
            "REPORTE",
            null,
            String.format("Historial de rutas - Vehículo ID:%d - Rutas: %d", vehiculoId, rutas.size())
        );
    }

    // Reporte: Historial de mantenimientos de un vehículo
    public void reporteMantenimientosVehiculo(int vehiculoId) throws SQLException {
        Vehiculo vehiculo = vehiculoDAO.buscarPorId(vehiculoId);
        if (vehiculo == null) throw new IllegalArgumentException("Vehículo no encontrado");

        List<Mantenimiento> mantenimientos = mantenimientoDAO.listarPorVehiculo(vehiculoId);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║        HISTORIAL DE MANTENIMIENTOS                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println("Vehículo: " + vehiculo.getPlaca() + " - " + vehiculo.getMarca() + " " + vehiculo.getModelo());
        System.out.println("Total de mantenimientos: " + mantenimientos.size());
        System.out.println("----------------------------------------------------------------");

        if (mantenimientos.isEmpty()) {
            System.out.println("No hay mantenimientos registrados para este vehículo.");
        } else {
            System.out.printf("%-5s %-12s %-30s %-12s%n", "ID", "Fecha", "Descripción", "Costo");
            System.out.println("----------------------------------------------------------------");
            for (Mantenimiento m : mantenimientos) {
                System.out.printf("%-5d %-12s %-30s $%-11.2f%n",
                    m.getId(),
                    m.getFecha().toString(),
                    m.getDescripcion().length() > 30 ? m.getDescripcion().substring(0, 27) + "..." : m.getDescripcion(),
                    m.getCosto()
                );
            }
        }
        System.out.println("================================================================\n");

        // Registrar en auditoría
        auditoriaDAO.registrar(
            "GENERAR_REPORTE",
            "REPORTE",
            null,
            String.format("Historial mantenimientos - Vehículo ID:%d - Total: %d", vehiculoId, mantenimientos.size())
        );
    }

    // Reporte: Estado actual de todos los paquetes
    public void reporteEstadoPaquetes() throws SQLException {
        List<Paquete> paquetes = paqueteDAO.listarTodos();

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║        REPORTE DE ESTADO DE PAQUETES                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println("Total de paquetes: " + paquetes.size());
        System.out.println("----------------------------------------------------------------");

        // Contar por estado
        int enBodega = 0, asignados = 0, enTransito = 0, entregados = 0, devueltos = 0;
        for (Paquete p : paquetes) {
            switch (p.getEstado()) {
                case "En Bodega" -> enBodega++;
                case "Asignado a Ruta" -> asignados++;
                case "En Tránsito" -> enTransito++;
                case "Entregado" -> entregados++;
                case "Devuelto" -> devueltos++;
            }
        }

        System.out.println("En Bodega:        " + enBodega);
        System.out.println("Asignado a Ruta:  " + asignados);
        System.out.println("En Tránsito:      " + enTransito);
        System.out.println("Entregado:        " + entregados);
        System.out.println("Devuelto:         " + devueltos);
        System.out.println("----------------------------------------------------------------");

        System.out.printf("%-15s %-15s %-15s %-20s%n", "Código", "Peso (kg)", "Estado", "Destino");
        System.out.println("----------------------------------------------------------------");
        for (Paquete p : paquetes) {
            System.out.printf("%-15s %-15.2f %-15s %-20s%n",
                p.getCodigoSeguimiento(),
                p.getPeso(),
                p.getEstado(),
                p.getDireccionDestino().length() > 20 ? p.getDireccionDestino().substring(0, 17) + "..." : p.getDireccionDestino()
            );
        }
        System.out.println("================================================================\n");

        // Registrar en auditoría
        auditoriaDAO.registrar(
            "GENERAR_REPORTE",
            "REPORTE",
            null,
            String.format("Estado de paquetes - Total: %d", paquetes.size())
        );
    }

    // Reporte: Rutas activas (en curso)
    public void reporteRutasActivas() throws SQLException {
        List<Ruta> rutasActivas = rutaDAO.listarPorEstado("En Curso");

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║        RUTAS ACTIVAS (EN CURSO)                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println("Total de rutas activas: " + rutasActivas.size());
        System.out.println("----------------------------------------------------------------");

        if (rutasActivas.isEmpty()) {
            System.out.println("No hay rutas activas en este momento.");
        } else {
            System.out.printf("%-5s %-12s %-20s %-20s %-10s%n", "ID", "Fecha", "Vehículo", "Conductor", "Entregas");
            System.out.println("----------------------------------------------------------------");
            for (Ruta r : rutasActivas) {
                Vehiculo v = vehiculoDAO.buscarPorId(r.getVehiculoId());
                Conductor c = conductorDAO.buscarPorId(r.getConductorId());
                List<Entrega> entregas = entregaDAO.listarPorRuta(r.getId());

                System.out.printf("%-5d %-12s %-20s %-20s %-10d%n",
                    r.getId(),
                    r.getFecha().toString(),
                    v.getPlaca(),
                    c.getNombre(),
                    entregas.size()
                );
            }
        }
        System.out.println("================================================================\n");

        // Registrar en auditoría
        auditoriaDAO.registrar(
            "GENERAR_REPORTE",
            "REPORTE",
            null,
            String.format("Rutas activas - Total: %d", rutasActivas.size())
        );
    }

    // Reporte: Exportar auditoría a archivo
    public void exportarAuditoriaAArchivo(LocalDateTime inicio, LocalDateTime fin, String nombreArchivo) throws SQLException {
        List<Auditoria> registros = auditoriaDAO.listarPorFecha(inicio, fin);

        try (FileWriter fw = new FileWriter(nombreArchivo);
             PrintWriter pw = new PrintWriter(fw)) {

            pw.println("╔════════════════════════════════════════════════════════════════╗");
            pw.println("║        REPORTE DE AUDITORÍA - RAPIDEXPRESS                     ║");
            pw.println("╚════════════════════════════════════════════════════════════════╝");
            pw.println("Período: " + inicio + " al " + fin);
            pw.println("Total de registros: " + registros.size());
            pw.println("================================================================");
            pw.println();

            for (Auditoria a : registros) {
                pw.printf("[%s] %s | %s | ID:%s | %s | Usuario:%s%n",
                    a.getFechaHora().toString(),
                    a.getOperacion(),
                    a.getEntidad(),
                    a.getEntidadId() != null ? a.getEntidadId().toString() : "N/A",
                    a.getDetalles(),
                    a.getUsuario()
                );
            }

            pw.println();
            pw.println("================================================================");
            pw.println("Fin del reporte");

            System.out.println("✓ Reporte de auditoría exportado exitosamente a: " + nombreArchivo);

        } catch (IOException e) {
            System.err.println("Error al exportar auditoría: " + e.getMessage());
            throw new RuntimeException("Error al exportar auditoría", e);
        }

        // Registrar en auditoría
        auditoriaDAO.registrar(
            "EXPORTAR_AUDITORIA",
            "REPORTE",
            null,
            String.format("Auditoría exportada - Registros: %d - Archivo: %s", registros.size(), nombreArchivo)
        );
    }

    // Reporte: Resumen general del sistema
    public void reporteResumenGeneral() throws SQLException {
        int totalVehiculos = vehiculoDAO.listarTodos().size();
        int vehiculosDisponibles = vehiculoDAO.listarPorEstado("Disponible").size();
        int totalConductores = conductorDAO.listarTodos().size();
        int conductoresActivos = conductorDAO.listarPorEstado("Activo").size();
        int totalPaquetes = paqueteDAO.listarTodos().size();
        int paquetesEnBodega = paqueteDAO.listarPorEstado("En Bodega").size();
        int paquetesEntregados = paqueteDAO.listarPorEstado("Entregado").size();
        int rutasActivas = rutaDAO.listarPorEstado("En Curso").size();
        int totalRutas = rutaDAO.listarTodos().size();

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║        RESUMEN GENERAL DEL SISTEMA RAPIDEXPRESS                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("FLOTA DE VEHÍCULOS:");
        System.out.println("  Total de vehículos:      " + totalVehiculos);
        System.out.println("  Vehículos disponibles:   " + vehiculosDisponibles);
        System.out.println();
        System.out.println("PERSONAL:");
        System.out.println("  Total de conductores:    " + totalConductores);
        System.out.println("  Conductores activos:     " + conductoresActivos);
        System.out.println();
        System.out.println("PAQUETES:");
        System.out.println("  Total de paquetes:       " + totalPaquetes);
        System.out.println("  En bodega:               " + paquetesEnBodega);
        System.out.println("  Entregados:              " + paquetesEntregados);
        System.out.println();
        System.out.println("RUTAS:");
        System.out.println("  Total de rutas:          " + totalRutas);
        System.out.println("  Rutas activas:           " + rutasActivas);
        System.out.println("================================================================\n");

        // Registrar en auditoría
        auditoriaDAO.registrar(
            "GENERAR_REPORTE",
            "REPORTE",
            null,
            "Resumen general del sistema"
        );
    }
    
    
        public void mostrarDashboard() throws SQLException {
        int vehiculosDisponibles = vehiculoDAO.listarPorEstado("Disponible").size();
        int conductoresActivos = conductorDAO.listarPorEstado("Activo").size();
        int paquetesEnTransito = paqueteDAO.listarPorEstado("En Transito").size();


        System.out.println("\n        DASHBOARD - ESTADÍSTICAS EN TIEMPO REAL                 ");
        System.out.println();
        System.out.println("  VEHÍCULOS DISPONIBLES:   " + vehiculosDisponibles);
        System.out.println();
        System.out.println("  CONDUCTORES ACTIVOS:     " + conductoresActivos);
        System.out.println();
        System.out.println("  PAQUETES EN TRÁNSITO:    " + paquetesEnTransito);
        System.out.println();
        System.out.println("================================================================\n");

    }
    
}