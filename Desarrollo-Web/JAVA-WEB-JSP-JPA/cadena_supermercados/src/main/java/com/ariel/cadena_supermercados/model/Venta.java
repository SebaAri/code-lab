package com.ariel.cadena_supermercados.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha de la venta es obligatoria")
    private LocalDate fecha;

    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private Integer cantidad;

    @Min(value = 0, message = "El total no puede ser negativo")
    private Double total;

    // ✅ Relación ManyToOne con Sucursal (UNA sola)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sucursal_id", nullable = false)
    @JsonIgnore
    private Sucursal sucursal;

    // ✅ Relación ManyToMany con Producto
    @ManyToMany
    @JoinTable(
            name = "detalle_venta",
            joinColumns = @JoinColumn(name = "venta_id"),
            inverseJoinColumns = @JoinColumn(name = "producto_id")
    )
    private List<Producto> productos = new ArrayList<>();

    // Constructor vacío (requerido por JPA)
    public Venta() {
        this.fecha = LocalDate.now();
    }

    // ✅ Constructor con argumentos (sin id)
    public Venta(LocalDate fecha, Integer cantidad, Double total,
                 Sucursal sucursal, List<Producto> productos) {
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.total = total;
        this.sucursal = sucursal;
        this.productos = productos;
    }

    // ✅ Métodos helper para mantener la consistencia bidireccional
    public void addProducto(Producto producto) {
        productos.add(producto);
        producto.getVentas().add(this);  // sincroniza el lado inverso
    }

    public void removeProducto(Producto producto) {
        productos.remove(producto);
        producto.getVentas().remove(this);  // sincroniza el lado inverso
    }
}