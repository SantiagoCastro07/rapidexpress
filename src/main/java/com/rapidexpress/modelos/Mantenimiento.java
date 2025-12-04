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

}