package com.rapidexpress.modelos;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Mantenimiento {
    private Integer id;
    private Integer vehiculoId;
    private LocalDate fecha;
    private String descripcion;
    private BigDecimal costo;

    public Mantenimiento() {}

    public Mantenimiento(Integer vehiculoId, LocalDate fecha, String descripcion, BigDecimal costo) {
        this.vehiculoId = vehiculoId;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.costo = costo;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(Integer vehiculoId) { this.vehiculoId = vehiculoId; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getCosto() { return costo; }
    public void setCosto(BigDecimal costo) { this.costo = costo; }
}