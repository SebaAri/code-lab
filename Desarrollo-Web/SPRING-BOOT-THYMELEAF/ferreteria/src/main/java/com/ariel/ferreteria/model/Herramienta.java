
package com.ariel.ferreteria.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Herramienta {
    @Id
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

 
    
    
    
    
}
