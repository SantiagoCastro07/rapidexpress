package com.rapidexpress;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.rapidexpress.modelos.Conductor;
import com.rapidexpress.modelos.Entrega;
import com.rapidexpress.modelos.Paquete;
import com.rapidexpress.modelos.Persona;
import com.rapidexpress.modelos.Ruta;
import com.rapidexpress.modelos.Vehiculo;
import com.rapidexpress.servicios.ConductorServicio;
import com.rapidexpress.servicios.PaqueteServicio;
import com.rapidexpress.servicios.ReporteServicio;
import com.rapidexpress.servicios.RutaServicio;
import com.rapidexpress.servicios.VehiculoServicio;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    // Servicios (tus implementaciones)
    private static final VehiculoServicio vehiculoServ = new VehiculoServicio();
    private static final ConductorServicio conductorServ = new ConductorServicio();
    private static final PaqueteServicio paqueteServ = new PaqueteServicio();
    private static final RutaServicio rutaServ = new RutaServicio();
    private static final ReporteServicio reporteServ = new ReporteServicio();

    public static void main(String[] args) throws SQLException {
        printlnBanner();
        mostrarDashboard();
        while (true) {
            try {
                mostrarMenuPrincipal();
                String opt = readLine("> Opción: ");
                switch (opt) {
                    case "1" -> menuVehiculos();
                    case "2" -> menuConductores();
                    case "3" -> menuPaquetes();
                    case "4" -> menuRutas();
                    case "5" -> menuReportes();
                    case "0" -> {
                        System.out.println("\n¡Gracias por usar RAPIDEXPRESS! Hasta pronto.");
                        return;
                    }
                    default -> System.out.println("❌ Opción no válida.");
                }
            } catch (SQLException ex) {
                System.err.println("❌ Error de base de datos: " + ex.getMessage());
                ex.printStackTrace();
            } catch (Exception ex) {
                System.err.println("❌ Error: " + ex.getMessage());
            }
        }
    }

    /* -------------------------
       Menús y operaciones
       ------------------------- */

    private static void mostrarMenuPrincipal() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    MENÚ PRINCIPAL                              ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  1 - Gestión de Vehículos                                      ║");
        System.out.println("║  2 - Gestión de Conductores                                    ║");
        System.out.println("║  3 - Gestión de Paquetes                                       ║");
        System.out.println("║  4 - Gestión de Rutas y Entregas                               ║");
        System.out.println("║  5 - Reportes y Auditoría                                      ║");
        System.out.println("║  0 - Salir                                                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }

    /* --------------- Vehículos --------------- */

    private static void menuVehiculos() throws SQLException {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTIÓN DE VEHÍCULOS                              ║");
            System.out.println("╠════════════════════════════════════════════════════════════════╣");
            System.out.println("║  1 - Registrar nuevo vehículo                                  ║");
            System.out.println("║  2 - Actualizar vehículo                                       ║");
            System.out.println("║  3 - Cambiar estado de vehículo                                ║");
            System.out.println("║  4 - Registrar mantenimiento                                   ║");
            System.out.println("║  5 - Listar todos los vehículos                                ║");
            System.out.println("║  6 - Listar vehículos disponibles                              ║");
            System.out.println("║  7 - Ver historial de mantenimientos                           ║");
            System.out.println("║  0 - Volver al menú principal                                  ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝");

            String opt = readLine("> Opción: ");
            switch (opt) {
                case "1" -> registrarVehiculo();
                case "2" -> actualizarVehiculo();
                case "3" -> cambiarEstadoVehiculo();
                case "4" -> registrarMantenimiento();
                case "5" -> listarVehiculos();
                case "6" -> listarVehiculosDisponibles();
                case "7" -> verHistorialMantenimientos();
                case "0" -> { return; }
                default -> System.out.println("❌ Opción no válida.");
            }
        }
    }

    private static void registrarVehiculo() throws SQLException {
        System.out.println("\n--- REGISTRAR NUEVO VEHÍCULO ---");
        String placa = readNonEmpty("Placa: ");
        String marca = readNonEmpty("Marca: ");
        String modelo = readNonEmpty("Modelo: ");
        int anio = readInt("Año: ");
        int capacidad = readInt("Capacidad (kg): ");

        Vehiculo v = vehiculoServ.registrarVehiculo(placa, marca, modelo, anio, capacidad);
        System.out.println("✓ Vehículo registrado exitosamente con ID: " + v.getId());
    }

    private static void actualizarVehiculo() throws SQLException {
        System.out.println("\n--- ACTUALIZAR VEHÍCULO ---");
        listarVehiculos(); // muestra para que el usuario vea ids
        int id = readInt("ID del vehículo a actualizar: ");
        Vehiculo v = vehiculoServ.buscarPorId(id);
        if (v == null) {
            System.out.println("❌ Vehículo no encontrado.");
            return;
        }

        System.out.println("Datos actuales: " + v.getPlaca() + " - " + v.getMarca() + " " + v.getModelo());
        String placa = readLine("Nueva placa (Enter para mantener): ");
        if (!placa.isEmpty()) v.setPlaca(placa);

        String marca = readLine("Nueva marca (Enter para mantener): ");
        if (!marca.isEmpty()) v.setMarca(marca);

        String modelo = readLine("Nuevo modelo (Enter para mantener): ");
        if (!modelo.isEmpty()) v.setModelo(modelo);

        String anioStr = readLine("Nuevo año (Enter para mantener): ");
        if (!anioStr.isEmpty()) v.setAnio(Integer.parseInt(anioStr));

        String capStr = readLine("Nueva capacidad (Enter para mantener): ");
        if (!capStr.isEmpty()) v.setCapacidad(Integer.parseInt(capStr));

        vehiculoServ.actualizarVehiculo(v);
        System.out.println("✓ Vehículo actualizado exitosamente.");
    }

    private static void cambiarEstadoVehiculo() throws SQLException {
        System.out.println("\n--- CAMBIAR ESTADO VEHÍCULO ---");
        listarVehiculos();
        int id = readInt("ID del vehículo: ");
        System.out.println("Estados disponibles: Disponible, En Ruta, En Mantenimiento");
        String estado = readNonEmpty("Nuevo estado: ");
        vehiculoServ.cambiarEstado(id, estado);
        System.out.println("✓ Estado actualizado exitosamente.");
    }

    private static void registrarMantenimiento() throws SQLException {
        System.out.println("\n--- REGISTRAR MANTENIMIENTO ---");
        listarVehiculos();
        int vehiculoId = readInt("ID del vehículo: ");
        LocalDate fecha = readDateAllowToday("Fecha (YYYY-MM-DD) o Enter para hoy: ");
        String descripcion = readNonEmpty("Descripción: ");
        BigDecimal costo = readBigDecimal("Costo: ");

        vehiculoServ.registrarMantenimiento(vehiculoId, fecha, descripcion, costo);
        System.out.println("✓ Mantenimiento registrado. El vehículo ahora está 'En Mantenimiento'.");
    }

    private static void listarVehiculos() throws SQLException {
        List<Vehiculo> vehiculos = vehiculoServ.listarTodos();
        System.out.println("\n--- LISTA DE VEHÍCULOS ---");
        System.out.printf("%-5s %-12s %-15s %-15s %-6s %-12s %-20s%n",
                "ID", "Placa", "Marca", "Modelo", "Año", "Capacidad", "Estado");
        System.out.println("------------------------------------------------------------------------------------");
        for (Vehiculo v : vehiculos) {
            System.out.printf("%-5d %-12s %-15s %-15s %-6d %-12d %-20s%n",
                    v.getId(), v.getPlaca(), v.getMarca(), v.getModelo(),
                    v.getAnio(), v.getCapacidad(), v.getEstado());
        }
    }

    private static void listarVehiculosDisponibles() throws SQLException {
        List<Vehiculo> vehiculos = vehiculoServ.listarDisponibles();
        System.out.println("\n--- VEHÍCULOS DISPONIBLES ---");
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos disponibles.");
            return;
        }
        System.out.printf("%-5s %-12s %-15s %-15s %-12s%n", "ID", "Placa", "Marca", "Modelo", "Capacidad");
        System.out.println("----------------------------------------------------------------");
        for (Vehiculo v : vehiculos) {
            System.out.printf("%-5d %-12s %-15s %-15s %-12d%n",
                    v.getId(), v.getPlaca(), v.getMarca(), v.getModelo(), v.getCapacidad());
        }
    }

    private static void verHistorialMantenimientos() throws SQLException {
        listarVehiculos();
        int vehiculoId = readInt("ID del vehículo: ");
        reporteServ.reporteMantenimientosVehiculo(vehiculoId);
    }

    /* --------------- Conductores --------------- */

    private static void menuConductores() throws SQLException {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTIÓN DE CONDUCTORES                            ║");
            System.out.println("╠════════════════════════════════════════════════════════════════╣");
            System.out.println("║  1 - Registrar nuevo conductor                                 ║");
            System.out.println("║  2 - Actualizar conductor                                      ║");
            System.out.println("║  3 - Cambiar estado de conductor                               ║");
            System.out.println("║  4 - Listar todos los conductores                              ║");
            System.out.println("║  5 - Listar conductores activos                                ║");
            System.out.println("║  0 - Volver al menú principal                                  ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝");

            String opt = readLine("> Opción: ");
            switch (opt) {
                case "1" -> registrarConductor();
                case "2" -> actualizarConductor();
                case "3" -> cambiarEstadoConductor();
                case "4" -> listarConductores();
                case "5" -> listarConductoresActivos();
                case "0" -> { return; }
                default -> System.out.println("❌ Opción no válida.");
            }
        }
    }

    private static void registrarConductor() throws SQLException {
        System.out.println("\n--- REGISTRAR NUEVO CONDUCTOR ---");
        String identificacion = readNonEmpty("Identificación: ");
        String nombre = readNonEmpty("Nombre completo: ");
        String tipoLicencia = readNonEmpty("Tipo de licencia (A1, A2, B1, B2, C1, etc.): ");
        String numeroContacto = readNonEmpty("Número de contacto: ");

        Conductor c = conductorServ.registrarConductor(identificacion, nombre, tipoLicencia, numeroContacto);
        System.out.println("✓ Conductor registrado exitosamente con ID: " + c.getId());
    }

    private static void actualizarConductor() throws SQLException {
        listarConductores();
        int id = readInt("ID del conductor a actualizar: ");
        Conductor c = conductorServ.buscarPorId(id);
        if (c == null) {
            System.out.println("❌ Conductor no encontrado.");
            return;
        }

        System.out.println("Datos actuales: " + c.getNombre() + " - " + c.getIdentificacion());
        String ident = readLine("Nueva identificación (Enter para mantener): ");
        if (!ident.isEmpty()) c.setIdentificacion(ident);

        String nombre = readLine("Nuevo nombre (Enter para mantener): ");
        if (!nombre.isEmpty()) c.setNombre(nombre);

        String lic = readLine("Nuevo tipo licencia (Enter para mantener): ");
        if (!lic.isEmpty()) c.setTipoLicencia(lic);

        String contacto = readLine("Nuevo contacto (Enter para mantener): ");
        if (!contacto.isEmpty()) c.setNumeroContacto(contacto);

        conductorServ.actualizarConductor(c);
        System.out.println("✓ Conductor actualizado exitosamente.");
    }

    private static void cambiarEstadoConductor() throws SQLException {
        listarConductores();
        int id = readInt("ID del conductor: ");
        System.out.println("Estados disponibles: Activo, De Vacaciones, Inactivo");
        String estado = readNonEmpty("Nuevo estado: ");
        conductorServ.cambiarEstado(id, estado);
        System.out.println("✓ Estado actualizado exitosamente.");
    }

    private static void listarConductores() throws SQLException {
        List<Conductor> conductores = conductorServ.listarTodos();
        System.out.println("\n--- LISTA DE CONDUCTORES ---");
        System.out.printf("%-5s %-15s %-25s %-12s %-15s %-15s%n",
                "ID", "Identificación", "Nombre", "Licencia", "Contacto", "Estado");
        System.out.println("------------------------------------------------------------------------------------");
        for (Conductor c : conductores) {
            System.out.printf("%-5d %-15s %-25s %-12s %-15s %-15s%n",
                    c.getId(), c.getIdentificacion(), c.getNombre(),
                    c.getTipoLicencia(), c.getNumeroContacto(), c.getEstado());
        }
    }

    private static void listarConductoresActivos() throws SQLException {
        List<Conductor> conductores = conductorServ.listarActivos();
        System.out.println("\n--- CONDUCTORES ACTIVOS ---");
        if (conductores.isEmpty()) {
            System.out.println("No hay conductores activos.");
            return;
        }
        System.out.printf("%-5s %-15s %-25s %-12s%n", "ID", "Identificación", "Nombre", "Licencia");
        System.out.println("----------------------------------------------------------------");
        for (Conductor c : conductores) {
            System.out.printf("%-5d %-15s %-25s %-12s%n",
                    c.getId(), c.getIdentificacion(), c.getNombre(), c.getTipoLicencia());
        }
    }

    /* --------------- Paquetes --------------- */

    private static void menuPaquetes() throws SQLException {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTIÓN DE PAQUETES                               ║");
            System.out.println("╠════════════════════════════════════════════════════════════════╣");
            System.out.println("║  1 - Registrar nueva persona (remitente/destinatario)          ║");
            System.out.println("║  2 - Registrar nuevo paquete                                   ║");
            System.out.println("║  3 - Rastrear paquete por código                               ║");
            System.out.println("║  4 - Cambiar estado de paquete                                 ║");
            System.out.println("║  5 - Listar todos los paquetes                                 ║");
            System.out.println("║  6 - Listar paquetes en bodega                                 ║");
            System.out.println("║  7 - Listar personas registradas                               ║");
            System.out.println("║  0 - Volver al menú principal                                  ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝");

            String opt = readLine("> Opción: ");
            switch (opt) {
                case "1" -> registrarPersona();
                case "2" -> registrarPaquete();
                case "3" -> rastrearPaquete();
                case "4" -> cambiarEstadoPaquete();
                case "5" -> listarPaquetes();
                case "6" -> listarPaquetesEnBodega();
                case "7" -> listarPersonas();
                case "0" -> { return; }
                default -> System.out.println("❌ Opción no válida.");
            }
        }
    }

    private static void registrarPersona() throws SQLException {
        System.out.println("\n--- REGISTRAR PERSONA ---");
        String nombre = readNonEmpty("Nombre: ");
        String direccion = readNonEmpty("Dirección: ");
        String telefono = readNonEmpty("Teléfono: ");
        String email = readNonEmpty("Email: ");

        Persona p = paqueteServ.registrarPersona(nombre, direccion, telefono, email);
        System.out.println("✓ Persona registrada exitosamente con ID: " + p.getId());
    }

    private static void registrarPaquete() throws SQLException {
        System.out.println("\n--- REGISTRAR NUEVO PAQUETE ---");
        String descripcion = readNonEmpty("Descripción: ");
        BigDecimal peso = readBigDecimal("Peso (kg): ");
        String dimensiones = readNonEmpty("Dimensiones (ej: 30x20x15 cm): ");
        String direccionOrigen = readNonEmpty("Dirección de origen: ");
        String direccionDestino = readNonEmpty("Dirección de destino: ");
        listarPersonas();
        int remitenteId = readInt("ID del remitente: ");
        int destinatarioId = readInt("ID del destinatario: ");

        Paquete p = paqueteServ.registrarPaquete(descripcion, peso, dimensiones,
                direccionOrigen, direccionDestino, remitenteId, destinatarioId);
        System.out.println("✓ Paquete registrado exitosamente.");
        System.out.println("  Código de seguimiento: " + p.getCodigoSeguimiento());
        System.out.println("  ID: " + p.getId());
    }

    private static void rastrearPaquete() throws SQLException {
        System.out.println("\n--- RASTREAR PAQUETE ---");
        String codigo = readNonEmpty("Código de seguimiento: ");
        Paquete p = paqueteServ.rastrearPaquete(codigo);
        if (p == null) {
            System.out.println("❌ Paquete no encontrado.");
            return;
        }
        mostrarDetallePaquete(p);
    }

    private static void mostrarDetallePaquete(Paquete p) throws SQLException {
        System.out.println("\n--- INFORMACIÓN DEL PAQUETE ---");
        System.out.println("Código: " + p.getCodigoSeguimiento());
        System.out.println("Descripción: " + p.getDescripcion());
        System.out.println("Peso: " + p.getPeso() + " kg");
        System.out.println("Dimensiones: " + p.getDimensiones());
        System.out.println("Estado: " + p.getEstado());
        System.out.println("Origen: " + p.getDireccionOrigen());
        System.out.println("Destino: " + p.getDireccionDestino());

        Persona remitente = paqueteServ.buscarPersonaPorId(p.getRemitenteId());
        Persona destinatario = paqueteServ.buscarPersonaPorId(p.getDestinatarioId());
        System.out.println("Remitente: " + (remitente != null ? remitente.getNombre() : "N/A"));
        System.out.println("Destinatario: " + (destinatario != null ? destinatario.getNombre() : "N/A"));
    }

    private static void cambiarEstadoPaquete() throws SQLException {
        listarPaquetes();
        int id = readInt("ID del paquete: ");
        System.out.println("Estados: En Bodega, Asignado a Ruta, En Tránsito, Entregado, Devuelto");
        String estado = readNonEmpty("Nuevo estado: ");
        paqueteServ.cambiarEstado(id, estado);
        System.out.println("✓ Estado actualizado exitosamente.");
    }

    private static void listarPaquetes() throws SQLException {
        List<Paquete> paquetes = paqueteServ.listarTodos();
        System.out.println("\n--- LISTA DE PAQUETES ---");
        System.out.printf("%-5s %-15s %-20s %-10s %-20s %-20s%n",
                "ID", "Código", "Descripción", "Peso", "Estado", "Destino");
        System.out.println("------------------------------------------------------------------------------------");
        for (Paquete p : paquetes) {
            String desc = shortText(p.getDescripcion(), 20);
            String dest = shortText(p.getDireccionDestino(), 20);
            System.out.printf("%-5d %-15s %-20s %-10.2f %-20s %-20s%n",
                    p.getId(), p.getCodigoSeguimiento(), desc, p.getPeso(), p.getEstado(), dest);
        }
    }

    private static void listarPaquetesEnBodega() throws SQLException {
        List<Paquete> paquetes = paqueteServ.listarEnBodega();
        System.out.println("\n--- PAQUETES EN BODEGA ---");
        if (paquetes.isEmpty()) {
            System.out.println("No hay paquetes en bodega.");
            return;
        }
        System.out.printf("%-5s %-15s %-20s %-10s %-30s%n", "ID", "Código", "Descripción", "Peso", "Destino");
        System.out.println("--------------------------------------------------------------------------------");
        for (Paquete p : paquetes) {
            String desc = shortText(p.getDescripcion(), 20);
            String dest = shortText(p.getDireccionDestino(), 30);
            System.out.printf("%-5d %-15s %-20s %-10.2f %-30s%n",
                    p.getId(), p.getCodigoSeguimiento(), desc, p.getPeso(), dest);
        }
    }

    private static void listarPersonas() throws SQLException {
        List<Persona> personas = paqueteServ.listarPersonas();
        System.out.println("\n--- PERSONAS REGISTRADAS ---");
        if (personas.isEmpty()) {
            System.out.println("No hay personas registradas.");
            return;
        }
        System.out.printf("%-5s %-25s %-30s %-15s%n", "ID", "Nombre", "Dirección", "Teléfono");
        System.out.println("--------------------------------------------------------------------------------");
        for (Persona p : personas) {
            String dir = shortText(p.getDireccion(), 30);
            System.out.printf("%-5d %-25s %-30s %-15s%n",
                    p.getId(), p.getNombre(), dir, p.getTelefono());
        }
    }

    /* --------------- Rutas y entregas --------------- */

    private static void menuRutas() throws SQLException {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTIÓN DE RUTAS Y ENTREGAS                       ║");
            System.out.println("╠════════════════════════════════════════════════════════════════╣");
            System.out.println("║  1 - Crear nueva ruta                                          ║");
            System.out.println("║  2 - Asignar paquetes a ruta                                   ║");
            System.out.println("║  3 - Iniciar ruta                                              ║");
            System.out.println("║  4 - Actualizar estado de entrega                              ║");
            System.out.println("║  5 - Finalizar ruta                                            ║");
            System.out.println("║  6 - Listar todas las rutas                                    ║");
            System.out.println("║  7 - Listar rutas activas                                      ║");
            System.out.println("║  8 - Ver entregas de una ruta                                  ║");
            System.out.println("║  0 - Volver al menú principal                                  ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝");

            String opt = readLine("> Opción: ");
            switch (opt) {
                case "1" -> crearRuta();
                case "2" -> asignarPaquetes();
                case "3" -> iniciarRuta();
                case "4" -> actualizarEstadoEntrega();
                case "5" -> finalizarRuta();
                case "6" -> listarTodasRutas();
                case "7" -> listarRutasActivas();
                case "8" -> verEntregasRuta();
                case "0" -> { return; }
                default -> System.out.println("❌ Opción no válida.");
            }
        }
    }

    private static void crearRuta() throws SQLException {
        System.out.println("\n--- CREAR NUEVA RUTA ---");
        // Mostrar vehículos y conductores
        listarVehiculosDisponibles();
        int vehiculoId = readInt("ID del vehículo: ");

        listarConductoresActivos();
        int conductorId = readInt("ID del conductor: ");

        LocalDate fecha = readDateAllowToday("Fecha (YYYY-MM-DD) o Enter para hoy: ");
        Ruta r = rutaServ.crearRuta(vehiculoId, conductorId, fecha);
        System.out.println("\n✓ Ruta creada exitosamente con ID: " + r.getId());
        System.out.println("  Estado: " + r.getEstado());
    }

    private static void asignarPaquetes() throws SQLException {
        System.out.println("\n--- ASIGNAR PAQUETES A RUTA ---");
        listarTodasRutas();
        int rutaId = readInt("ID de la ruta: ");

        listarPaquetesEnBodega();
        String line = readNonEmpty("IDs de paquetes (separados por coma): ");
        String[] parts = line.split(",");
        List<Integer> ids = new ArrayList<>();
        for (String part : parts) {
            String t = part.trim();
            if (!t.isEmpty()) ids.add(Integer.parseInt(t));
        }

        rutaServ.asignarPaquetes(rutaId, ids);
        System.out.println("✓ Paquetes asignados exitosamente.");
    }

    private static void iniciarRuta() throws SQLException {
        System.out.println("\n--- INICIAR RUTA ---");
        listarTodasRutas();
        int rutaId = readInt("ID de la ruta a iniciar: ");
        rutaServ.iniciarRuta(rutaId);
        System.out.println("✓ Ruta iniciada exitosamente.");
    }

    private static void actualizarEstadoEntrega() throws SQLException {
        System.out.println("\n--- ACTUALIZAR ESTADO DE ENTREGA ---");
        listarTodasRutas();
        int rutaId = readInt("ID de la ruta: ");

        List<Entrega> entregas = rutaServ.listarEntregasPorRuta(rutaId);
        if (entregas.isEmpty()) {
            System.out.println("❌ No hay entregas en esta ruta.");
            return;
        }

        System.out.println("\n--- ENTREGAS DE LA RUTA ---");
        System.out.printf("%-5s %-15s %-30s %-15s%n", "ID", "Código", "Destino", "Estado");
        System.out.println("----------------------------------------------------------------------------");
        for (Entrega e : entregas) {
            Paquete p = paqueteServ.buscarPorId(e.getPaqueteId());
            String dest = p != null ? shortText(p.getDireccionDestino(), 30) : "N/A";
            System.out.printf("%-5d %-15s %-30s %-15s%n",
                    e.getId(), p != null ? p.getCodigoSeguimiento() : "N/A", dest, e.getEstado());
        }

        int entregaId = readInt("ID de la entrega a actualizar: ");
        System.out.println("Estados válidos: Pendiente, En Tránsito, Entregado, Devuelto");
        String estado = readNonEmpty("Nuevo estado: ");
        rutaServ.actualizarEstadoEntrega(entregaId, estado);
        System.out.println("✓ Estado actualizado correctamente.");
    }

    private static void finalizarRuta() throws SQLException {
        listarRutasActivas();
        int rutaId = readInt("ID de la ruta a finalizar: ");
        rutaServ.finalizarRuta(rutaId);
        System.out.println("✓ Ruta finalizada exitosamente.");
    }

    private static void listarTodasRutas() throws SQLException {
        List<Ruta> rutas = rutaServ.listarTodasLasRutas();
        System.out.println("\n--- TODAS LAS RUTAS ---");
        System.out.printf("%-5s %-12s %-15s %-20s %-12s%n", "ID", "Fecha", "Vehículo", "Conductor", "Estado");
        System.out.println("--------------------------------------------------------------------------");
        for (Ruta r : rutas) {
            Vehiculo v = vehiculoServ.buscarPorId(r.getVehiculoId());
            Conductor c = conductorServ.buscarPorId(r.getConductorId());
            System.out.printf("%-5d %-12s %-15s %-20s %-12s%n",
                    r.getId(), r.getFecha().toString(), v != null ? v.getPlaca() : "N/A", c != null ? c.getNombre() : "N/A", r.getEstado());
        }
    }

    private static void listarRutasActivas() throws SQLException {
        List<Ruta> rutas = rutaServ.listarRutasActivas();
        System.out.println("\n--- RUTAS ACTIVAS (EN CURSO) ---");
        if (rutas.isEmpty()) {
            System.out.println("No hay rutas activas en este momento.");
            return;
        }
        System.out.printf("%-5s %-12s %-15s %-20s %-10s%n", "ID", "Fecha", "Vehículo", "Conductor", "Entregas");
        System.out.println("----------------------------------------------------------------");
        for (Ruta r : rutas) {
            Vehiculo v = vehiculoServ.buscarPorId(r.getVehiculoId());
            Conductor c = conductorServ.buscarPorId(r.getConductorId());
            List<Entrega> entregas = rutaServ.listarEntregasPorRuta(r.getId());
            System.out.printf("%-5d %-12s %-15s %-20s %-10d%n",
                    r.getId(), r.getFecha().toString(), v != null ? v.getPlaca() : "N/A", c != null ? c.getNombre() : "N/A", entregas.size());
        }
    }

    private static void verEntregasRuta() throws SQLException {
        listarTodasRutas();
        int rutaId = readInt("ID de la ruta: ");
        List<Entrega> entregas = rutaServ.listarEntregasPorRuta(rutaId);
        if (entregas.isEmpty()) {
            System.out.println("❌ No hay entregas en esta ruta.");
            return;
        }

        System.out.println("\n--- ENTREGAS DE LA RUTA " + rutaId + " ---");
        System.out.printf("%-5s %-15s %-30s %-15s %-20s%n",
                "ID", "Código", "Destino", "Estado", "Fecha Entrega");
        System.out.println("------------------------------------------------------------------------------------");
        for (Entrega e : entregas) {
            Paquete p = paqueteServ.buscarPorId(e.getPaqueteId());
            String dest = p != null ? shortText(p.getDireccionDestino(), 30) : "N/A";
            String fecha = e.getFechaEntrega() != null ? e.getFechaEntrega().toString() : "N/A";
            System.out.printf("%-5d %-15s %-30s %-15s %-20s%n",
                    e.getId(), p != null ? p.getCodigoSeguimiento() : "N/A", dest, e.getEstado(), fecha);
        }
    }

    /* --------------- Reportes --------------- */

    private static void menuReportes() throws SQLException {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
            System.out.println("║              REPORTES Y AUDITORÍA                              ║");
            System.out.println("╠════════════════════════════════════════════════════════════════╣");
            System.out.println("║  1 - Entregas por conductor (rango de fechas)                  ║");
            System.out.println("║  2 - Historial de rutas de un vehículo                         ║");
            System.out.println("║  3 - Historial de mantenimientos de un vehículo                ║");
            System.out.println("║  4 - Estado de todos los paquetes                              ║");
            System.out.println("║  5 - Rutas activas en tiempo real                              ║");
            System.out.println("║  6 - Resumen general del sistema                               ║");
            System.out.println("║  7 - Exportar auditoría a archivo                              ║");
            System.out.println("║  0 - Volver al menú principal                                  ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝");

            String opt = readLine("> Opción: ");
            switch (opt) {
                case "1" -> reporteEntregasPorConductor();
                case "2" -> reporteHistorialRutasVehiculo();
                case "3" -> reporteMantenimientosVehiculo();
                case "4" -> reporteEstadoPaquetes();
                case "5" -> reporteRutasActivas();
                case "6" -> reporteResumenGeneral();
                case "7" -> exportarAuditoria();
                case "0" -> { return; }
                default -> System.out.println("❌ Opción no válida.");
            }
        }
    }

    private static void reporteEntregasPorConductor() throws SQLException {
        listarConductores();
        int conductorId = readInt("ID del conductor: ");
        LocalDate fechaInicio = readDate("Fecha inicio (YYYY-MM-DD): ");
        LocalDate fechaFin = readDate("Fecha fin (YYYY-MM-DD): ");
        reporteServ.reporteEntregasPorConductor(conductorId, fechaInicio, fechaFin);
    }

    private static void reporteHistorialRutasVehiculo() throws SQLException {
        listarVehiculos();
        int vehiculoId = readInt("ID del vehículo: ");
        reporteServ.reporteHistorialRutasVehiculo(vehiculoId);
    }

    private static void reporteMantenimientosVehiculo() throws SQLException {
        listarVehiculos();
        int vehiculoId = readInt("ID del vehículo: ");
        reporteServ.reporteMantenimientosVehiculo(vehiculoId);
    }

    private static void reporteEstadoPaquetes() throws SQLException {
        reporteServ.reporteEstadoPaquetes();
    }

    private static void reporteRutasActivas() throws SQLException {
        reporteServ.reporteRutasActivas();
    }

    private static void reporteResumenGeneral() throws SQLException {
        reporteServ.reporteResumenGeneral();
    }
    
    

    private static void exportarAuditoria() throws SQLException {
        System.out.println("\n--- EXPORTAR AUDITORÍA ---");
        LocalDateTime inicio = readDateTime("Fecha y hora inicio (YYYY-MM-DDTHH:MM:SS) ej: 2024-01-01T00:00:00: ");
        LocalDateTime fin = readDateTime("Fecha y hora fin (YYYY-MM-DDTHH:MM:SS) ej: 2024-12-31T23:59:59: ");
        String nombreArchivo = readNonEmpty("Nombre del archivo (ej: auditoria_2024.txt): ");
        reporteServ.exportarAuditoriaAArchivo(inicio, fin, nombreArchivo);
        System.out.println("✓ Auditoría exportada a " + nombreArchivo);
    }

    /* -------------------------
       Utilidades de entrada / salida
       ------------------------- */

    private static void printlnBanner() {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║        BIENVENIDO A RAPIDEXPRESS - SISTEMA DE GESTIÓN          ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }
    
    
    private static void mostrarDashboard() throws SQLException {
        reporteServ.mostrarDashboard();
    }

    
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.isEmpty()) {
                System.out.println("❌ Este campo no puede estar vacío. Intente nuevamente.");
            } else {
                return s;
            }
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.isEmpty()) {
                System.out.println("❌ Este campo no puede estar vacío. Intente de nuevo.");
                continue;
            }
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException ex) {
                System.out.println("❌ Debe ingresar un número válido. Intente de nuevo.");
            }
        }
    }

    private static BigDecimal readBigDecimal(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.isEmpty()) {
                System.out.println("❌ Este campo no puede estar vacío. Intente de nuevo.");
                continue;
            }
            try {
                return new BigDecimal(s);
            } catch (NumberFormatException ex) {
                System.out.println("❌ Formato de número inválido. Use sólo dígitos y opcionalmente decimal. Ej: 12.50");
            }
        }
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.isEmpty()) {
                System.out.println("❌ La fecha no puede estar vacía. Intente nuevamente.");
                continue;
            }
            try {
                return LocalDate.parse(s);
            } catch (DateTimeParseException ex) {
                System.out.println("❌ Formato inválido. Use YYYY-MM-DD. Ejemplo: 2024-11-01");
            }
        }
    }

    private static LocalDate readDateAllowToday(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.isEmpty()) return LocalDate.now();
            try {
                return LocalDate.parse(s);
            } catch (DateTimeParseException ex) {
                System.out.println("❌ Formato inválido. Use YYYY-MM-DD. Ejemplo: 2024-11-01");
            }
        }
    }

    private static LocalDateTime readDateTime(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.isEmpty()) {
                System.out.println("❌ La fecha y hora no puede estar vacía. Intente nuevamente.");
                continue;
            }
            try {
                return LocalDateTime.parse(s);
            } catch (DateTimeParseException ex) {
                System.out.println("❌ Formato inválido. Use YYYY-MM-DDTHH:MM:SS. Ejemplo: 2024-01-01T00:00:00");
            }
        }
    }

    private static String shortText(String s, int maxLen) {
        if (s == null) return "";
        return s.length() > maxLen ? s.substring(0, Math.max(0, maxLen - 3)) + "..." : s;
    }
}