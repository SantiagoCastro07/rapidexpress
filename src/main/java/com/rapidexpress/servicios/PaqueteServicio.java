package com.rapidexpress.servicios;

import com.rapidexpress.dao.PaqueteDAO;
import com.rapidexpress.dao.PersonaDAO;
import com.rapidexpress.dao.AuditoriaDAO;
import com.rapidexpress.modelos.Paquete;
import com.rapidexpress.modelos.Persona;

import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class PaqueteServicio {

    private final PaqueteDAO paqueteDAO = new PaqueteDAO();
    private final PersonaDAO personaDAO = new PersonaDAO();
    private final AuditoriaDAO auditoriaDAO = new AuditoriaDAO();

    // Registrar nuevo paquete con generación automática de código de seguimiento
    public Paquete registrarPaquete(String descripcion, BigDecimal peso, String dimensiones,
                                    String direccionOrigen, String direccionDestino,
                                    int remitenteId, int destinatarioId) throws SQLException {
        
        // Validar que remitente y destinatario existen
        if (personaDAO.buscarPorId(remitenteId) == null) {
            throw new IllegalArgumentException("Remitente no encontrado");
        }
        if (personaDAO.buscarPorId(destinatarioId) == null) {
            throw new IllegalArgumentException("Destinatario no encontrado");
        }
        
        // Generar código de seguimiento único
        String codigoSeguimiento = generarCodigoSeguimiento();
        
        Paquete p = new Paquete(codigoSeguimiento, descripcion, peso, dimensiones,
                                direccionOrigen, direccionDestino, remitenteId, destinatarioId);
        Paquete creado = paqueteDAO.crear(p);
        
        // Auditoría
        auditoriaDAO.registrar(
            "CREAR_PAQUETE",
            "PAQUETE",
            creado.getId(),
            String.format("Paquete creado: %s - Peso: %s kg - Destino: %s", 
                codigoSeguimiento, peso.toString(), direccionDestino)
        );
        
        return creado;
    }

    // Generar código de seguimiento único
    private String generarCodigoSeguimiento() {
        return "PKG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    // Cambiar estado del paquete
    public void cambiarEstado(int paqueteId, String nuevoEstado) throws SQLException {
        Paquete p = paqueteDAO.buscarPorId(paqueteId);
        if (p == null) throw new IllegalArgumentException("Paquete no encontrado");
        
        String estadoAnterior = p.getEstado();
        paqueteDAO.actualizarEstado(paqueteId, nuevoEstado);
        
        // Auditoría
        auditoriaDAO.registrar(
            "CAMBIO_ESTADO_PAQUETE",
            "PAQUETE",
            paqueteId,
            String.format("Estado cambiado de '%s' a '%s' - Código: %s", 
                estadoAnterior, nuevoEstado, p.getCodigoSeguimiento())
        );
    }

    // Rastrear paquete por código de seguimiento
    public Paquete rastrearPaquete(String codigoSeguimiento) throws SQLException {
        return paqueteDAO.buscarPorCodigo(codigoSeguimiento);
    }

    // Listar paquetes disponibles en bodega
    public List<Paquete> listarEnBodega() throws SQLException {
        return paqueteDAO.listarPorEstado("En Bodega");
    }

    public Paquete buscarPorId(int id) throws SQLException {
        return paqueteDAO.buscarPorId(id);
    }

    public List<Paquete> listarTodos() throws SQLException {
        return paqueteDAO.listarTodos();
    }

    // Registrar persona (remitente o destinatario)
    public Persona registrarPersona(String nombre, String direccion, String telefono, String email) throws SQLException {
        Persona p = new Persona(nombre, direccion, telefono, email);
        return personaDAO.crear(p);
    }

    public List<Persona> listarPersonas() throws SQLException {
        return personaDAO.listarTodos();
    }

    public Persona buscarPersonaPorId(int id) throws SQLException {
        return personaDAO.buscarPorId(id);
    }
}