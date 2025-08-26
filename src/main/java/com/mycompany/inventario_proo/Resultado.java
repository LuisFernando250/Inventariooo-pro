package com.mycompany.inventario_proo;


public class Resultado {
    // Atributos: nombre, precio y cantidad
    private String nombre;
    private double precio;
    private int cantidad;

    // ----- Constructores -----
    public Resultado() {
        // vacío a propósito
    }

    public Resultado(String nombre) {
        this.nombre = nombre;
    }

    public Resultado(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public Resultado(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // ----- Representación en texto -----
    @Override
    public String toString() {
        return "Resultado -> nombre=" + nombre + ", precio=" + precio + ", cantidad=" + cantidad;
    }
}




