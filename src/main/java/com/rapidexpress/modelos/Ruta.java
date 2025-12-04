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

}