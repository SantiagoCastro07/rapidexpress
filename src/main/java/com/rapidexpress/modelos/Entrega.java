package com.rapidexpress.modelos;

import java.time.LocalDateTime;

public class Entrega {
    private Integer id;
    private Integer rutaId;
    private Integer paqueteId;
    private String estado;
    private LocalDateTime fechaEntrega;

    public Entrega() {}

    public Entrega(Integer rutaId, Integer paqueteId, String estado) {
        this.rutaId = rutaId;
        this.paqueteId = paqueteId;
        this.estado = estado;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getRutaId() { return rutaId; }
    public void setRutaId(Integer rutaId) { this.rutaId = rutaId; }
    public Integer getPaqueteId() { return paqueteId; }
    public void setPaqueteId(Integer paqueteId) { this.paqueteId = paqueteId; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDateTime getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDateTime fechaEntrega) { this.fechaEntrega = fechaEntrega; }
}