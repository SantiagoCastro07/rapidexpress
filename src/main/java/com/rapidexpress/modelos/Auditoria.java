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

}