package com.ariel.cadena_supermercados.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String direccion;
    private String ciudad;
    private String telefono;
    private String gerente;

    @OneToMany(mappedBy = "sucursal")
    private List<Venta> ventas;

    public Sucursal() {
    }

    public Sucursal(Long id, String nombre, String direccion,
                    String ciudad, String telefono, String gerente) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.gerente = gerente;
    }
}