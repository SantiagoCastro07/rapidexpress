package com.rapidexpress.modelos;

public class Persona {
    private Integer id;
    private String nombre;
    private String direccion;
    private String telefono;
    private String email;

    public Persona() {}

    public Persona(String nombre, String direccion, String telefono, String email) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
    }

}