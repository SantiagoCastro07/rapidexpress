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

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipoLicencia() { return tipoLicencia; }
    public void setTipoLicencia(String tipoLicencia) { this.tipoLicencia = tipoLicencia; }
    public String getNumeroContacto() { return numeroContacto; }
    public void setNumeroContacto(String numeroContacto) { this.numeroContacto = numeroContacto; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}