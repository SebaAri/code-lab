package com.ariel.cadena_supermercados.controller;

import com.ariel.cadena_supermercados.model.Venta;
import com.ariel.cadena_supermercados.service.IVentaService;
import com.ariel.cadena_supermercados.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;


    @GetMapping
    public ResponseEntity<List<Venta>> listarTodas() {
        List<Venta> ventas = ventaService.getVentas();
        return ResponseEntity.ok(ventas);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Venta> obtenerPorId(@PathVariable Long id) {
        try {
            Venta venta = ventaService.findVenta(id);
            if (venta == null) {
                throw new ResourceNotFoundException("No se encontró la venta con id: " + id);
            }
            return ResponseEntity.ok(venta);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping
    public ResponseEntity<Venta> crear(@Valid @RequestBody Venta venta) {
        // Al crear, el ID debe ser null (lo genera la BD)
        venta.setId(null);
        ventaService.saveVenta(venta);
        return ResponseEntity.status(HttpStatus.CREATED).body(venta);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Venta> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Venta venta) {

        // Verificar que exista (lanza excepción si no existe)
        Venta existente = ventaService.findVenta(id);
        if (existente == null) {
            throw new ResourceNotFoundException("No se encontró la venta con id: " + id);
        }

        // Asignar el ID de la URL al objeto
        venta.setId(id);
        ventaService.saveVenta(venta); // También puedes usar ventaService.editVenta(venta);

        return ResponseEntity.ok(venta);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            Venta existente = ventaService.findVenta(id);
            if (existente == null) {
                throw new ResourceNotFoundException("No se encontró la venta con id: " + id);
            }
            ventaService.deleteVenta(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}