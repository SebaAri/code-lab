package com.ariel.cadena_supermercados.repository;

import com.ariel.cadena_supermercados.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long>{
}