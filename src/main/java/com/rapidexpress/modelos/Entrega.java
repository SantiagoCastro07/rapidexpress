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

}