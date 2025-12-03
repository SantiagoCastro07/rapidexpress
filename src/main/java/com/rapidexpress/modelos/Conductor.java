package com.rapidexpress.modelos;

public class Conductor {
    private Integer id;
    private String identificacion;
    private String nombre;
    private String tipoLicencia;
    private String numeroContacto;
    private String estado;

    public Conductor() {}

    public Conductor(String identificacion, String nombre, String tipoLicencia, String numeroContacto) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.tipoLicencia = tipoLicencia;
        this.numeroContacto = numeroContacto;
        this.estado = "Activo";
    }

}