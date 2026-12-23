package com.ariel.cadena_supermercados.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la sucursal es obligatorio")
    private String nombre;

    private String direccion;
    private String ciudad;
    private String telefono;
    private String gerente;

    // ✅ Relación OneToMany (lado inverso)
    @OneToMany(mappedBy = "sucursal", fetch = FetchType.LAZY)
    private List<Venta> ventas = new ArrayList<>();

    // Constructor vacío (requerido por JPA)
    public Sucursal() {
    }

    // ✅ Constructor sin ID (lo genera la BD)
    public Sucursal(String nombre, String direccion, String ciudad,
                    String telefono, String gerente) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.gerente = gerente;
    }

    // ✅ Métodos helper para mantener la consistencia bidireccional
    public void addVenta(Venta venta) {
        ventas.add(venta);
        venta.setSucursal(this);  // sincroniza el lado propietario
    }

    public void removeVenta(Venta venta) {
        ventas.remove(venta);
        venta.setSucursal(null);  // desvincula la venta
    }
}