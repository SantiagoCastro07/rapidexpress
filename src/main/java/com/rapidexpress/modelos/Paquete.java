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

}