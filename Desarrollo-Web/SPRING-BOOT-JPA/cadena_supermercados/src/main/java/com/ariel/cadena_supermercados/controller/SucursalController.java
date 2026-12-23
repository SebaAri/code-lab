package com.ariel.cadena_supermercados.controller;

import com.ariel.cadena_supermercados.model.Sucursal;
import com.ariel.cadena_supermercados.service.ISucursalService;
import com.ariel.cadena_supermercados.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    @Autowired
    private ISucursalService sucursalService;


    @GetMapping
    public ResponseEntity<List<Sucursal>> listarTodas() {
        List<Sucursal> sucursales = sucursalService.getSucursales();
        return ResponseEntity.ok(sucursales);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Sucursal> obtenerPorId(@PathVariable Long id) {
        try {
            Sucursal sucursal = sucursalService.findSucursal(id);
            if (sucursal == null) {
                throw new ResourceNotFoundException("No se encontró la sucursal con id: " + id);
            }
            return ResponseEntity.ok(sucursal);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping
    public ResponseEntity<Sucursal> crear(@Valid @RequestBody Sucursal sucursal) {
        // Al crear, el ID debe ser null (lo genera la BD)
        sucursal.setId(null);
        sucursalService.saveSucursal(sucursal);
        return ResponseEntity.status(HttpStatus.CREATED).body(sucursal);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Sucursal> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Sucursal sucursal) {

        // Verificar que exista (lanza excepción si no existe)
        Sucursal existente = sucursalService.findSucursal(id);
        if (existente == null) {
            throw new ResourceNotFoundException("No se encontró la sucursal con id: " + id);
        }

        // Asignar el ID de la URL al objeto
        sucursal.setId(id);
        sucursalService.saveSucursal(sucursal); // También puedes usar sucursalService.editSucursal(sucursal);

        return ResponseEntity.ok(sucursal);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            Sucursal existente = sucursalService.findSucursal(id);
            if (existente == null) {
                throw new ResourceNotFoundException("No se encontró la sucursal con id: " + id);
            }
            sucursalService.deleteSucursal(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}