package com.rapidexpress.modelos;

import java.math.BigDecimal;

public class Paquete {
    private Integer id;
    private String codigoSeguimiento;
    private String descripcion;
    private BigDecimal peso;
    private String dimensiones;
    private String direccionOrigen;
    private String direccionDestino;
    private Integer remitenteId;
    private Integer destinatarioId;
    private String estado;

    public Paquete() {}

    public Paquete(String codigoSeguimiento, String descripcion, BigDecimal peso, String dimensiones,
                   String direccionOrigen, String direccionDestino, Integer remitenteId, Integer destinatarioId) {
        this.codigoSeguimiento = codigoSeguimiento;
        this.descripcion = descripcion;
        this.peso = peso;
        this.dimensiones = dimensiones;
        this.direccionOrigen = direccionOrigen;
        this.direccionDestino = direccionDestino;
        this.remitenteId = remitenteId;
        this.destinatarioId = destinatarioId;
        this.estado = "En Bodega";
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCodigoSeguimiento() { return codigoSeguimiento; }
    public void setCodigoSeguimiento(String codigoSeguimiento) { this.codigoSeguimiento = codigoSeguimiento; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getPeso() { return peso; }
    public void setPeso(BigDecimal peso) { this.peso = peso; }
    public String getDimensiones() { return dimensiones; }
    public void setDimensiones(String dimensiones) { this.dimensiones = dimensiones; }
    public String getDireccionOrigen() { return direccionOrigen; }
    public void setDireccionOrigen(String direccionOrigen) { this.direccionOrigen = direccionOrigen; }
    public String getDireccionDestino() { return direccionDestino; }
    public void setDireccionDestino(String direccionDestino) { this.direccionDestino = direccionDestino; }
    public Integer getRemitenteId() { return remitenteId; }
    public void setRemitenteId(Integer remitenteId) { this.remitenteId = remitenteId; }
    public Integer getDestinatarioId() { return destinatarioId; }
    public void setDestinatarioId(Integer destinatarioId) { this.destinatarioId = destinatarioId; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}