package com.ariel.cadena_supermercados.model;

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

    // ✅ Relación OneToMany bidireccional con Venta
    @ManyToMany(mappedBy = "productos")
    private List<Venta> ventas;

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

    // ✅ Métodos helper para mantener la consistencia bidireccional
    public void addVenta(Venta venta) {
        ventas.add(venta);
        venta.setProducto(this);
    }

    public void removeVenta(Venta venta) {
        ventas.remove(venta);
        venta.setProducto(null);
    }
}