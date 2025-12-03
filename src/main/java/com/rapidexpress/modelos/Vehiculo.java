package com.rapidexpress.modelos;

public class Vehiculo {
    private Integer id;
    private String placa;
    private String marca;
    private String modelo;
    private Integer anio;
    private Integer capacidad;
    private String estado;

    public Vehiculo() {}

    public Vehiculo(String placa, String marca, String modelo, Integer anio, Integer capacidad) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.capacidad = capacidad;
        this.estado = "Disponible";
    }

}