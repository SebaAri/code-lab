package com.ariel.cadena_supermercados.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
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

    // ✅ Relación ManyToOne con Producto (reemplaza idProducto)

    @ManyToOne
    @JoinColumn(name = "sucursal_id")
    private Sucursal sucursal;
    @ManyToMany
    @JoinTable(
            name = "detalle_venta",
            joinColumns = @JoinColumn(name = "venta_id"),
            inverseJoinColumns = @JoinColumn(name = "producto_id")
    )
    private List<Producto> productos;

    // ✅ Relación ManyToOne con Sucursal (reemplaza idSucursal)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sucursal", nullable = false)
    @NotNull(message = "La sucursal es obligatoria")
    private Sucursal sucursal;

    // Constructor vacío (requerido por JPA)
    public Venta() {
        this.fecha = LocalDate.now();
    }

    // Constructor con argumentos (sin id, se autogenera)
    public Venta(LocalDate fecha, Integer cantidad, Double total,
                 Producto producto, Sucursal sucursal) {
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.total = total;
        this.producto = producto;
        this.sucursal = sucursal;
    }
}