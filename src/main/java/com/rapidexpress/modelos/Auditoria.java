package com.rapidexpress.modelos;

import java.time.LocalDateTime;

public class Auditoria {
    private Integer id;
    private LocalDateTime fechaHora;
    private String operacion;
    private String entidad;
    private Integer entidadId;
    private String detalles;
    private String usuario;

    public Auditoria() {}

    public Auditoria(String operacion, String entidad, Integer entidadId, String detalles) {
        this.fechaHora = LocalDateTime.now();
        this.operacion = operacion;
        this.entidad = entidad;
        this.entidadId = entidadId;
        this.detalles = detalles;
        this.usuario = "SYSTEM";
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public String getOperacion() { return operacion; }
    public void setOperacion(String operacion) { this.operacion = operacion; }
    public String getEntidad() { return entidad; }
    public void setEntidad(String entidad) { this.entidad = entidad; }
    public Integer getEntidadId() { return entidadId; }
    public void setEntidadId(Integer entidadId) { this.entidadId = entidadId; }
    public String getDetalles() { return detalles; }
    public void setDetalles(String detalles) { this.detalles = detalles; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
}