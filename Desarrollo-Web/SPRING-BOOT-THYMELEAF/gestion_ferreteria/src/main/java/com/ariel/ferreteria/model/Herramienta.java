
package com.ariel.ferreteria.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity

public class Herramienta {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // ← AGREGAR ESTA LÍNEA
    private Long id;
    private String nombre;
    private String marca;
    private String categoria;
    private Double precio;
    private int cantidadDisponibleStock;
    private String descripcion;

    public Herramienta() {
    }

    public Herramienta(Long id, String nombre, String marca, String categoria, Double precio, int cantidadDisponibleStock, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidadDisponibleStock = cantidadDisponibleStock;
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public int getCantidadDisponibleStock() {
        return cantidadDisponibleStock;
    }

    public void setCantidadDisponibleStock(int cantidadDisponibleStock) {
        this.cantidadDisponibleStock = cantidadDisponibleStock;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }


 
    
    
    
    
}
