package com.ariel.ferreteria.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String nombreUsuario;

    @Column(nullable = false)
    private String password;  // ← guardará el hash BCrypt, no el texto plano

    @Column(nullable = false, length = 50)
    private String nombreCompleto;

    @Column(nullable = false)
    private String rol;  // "ADMIN" o "USER"

    @Column(nullable = false)
    private Boolean activo = true;
}