package com.ariel.cadena_supermercados.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String marca;

    private String categoria;

    @Min(value = 0, message = "El precio no puede ser negativo")
    private Double precio;

    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    private String descripcion;

    // ✅ Relación ManyToMany bidireccional (lado inverso)
    @ManyToMany(mappedBy = "productos")
    @JsonIgnore
    private List<Venta> ventas = new ArrayList<>();

    // Constructor vacío (requerido por JPA)
    public Producto() {
    }

    // Constructor con argumentos (sin id)
    public Producto(String nombre, String marca, String categoria,
                    Double precio, Integer stock, String descripcion) {
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
    }


}