package com.ariel.cadena_supermercados.repository;

import com.ariel.cadena_supermercados.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long>{
}