package com.rapidexpress.modelos;

import java.time.LocalDate;

public class Ruta {
    private Integer id;
    private Integer vehiculoId;
    private Integer conductorId;
    private LocalDate fecha;
    private String estado;

    public Ruta() {}

    public Ruta(Integer vehiculoId, Integer conductorId, LocalDate fecha) {
        this.vehiculoId = vehiculoId;
        this.conductorId = conductorId;
        this.fecha = fecha;
        this.estado = "Planificada";
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(Integer vehiculoId) { this.vehiculoId = vehiculoId; }
    public Integer getConductorId() { return conductorId; }
    public void setConductorId(Integer conductorId) { this.conductorId = conductorId; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}