package com.ariel.ferreteria.controller;

import com.ariel.ferreteria.model.Herramienta;
import com.ariel.ferreteria.service.IHerramientaService;
import com.ariel.ferreteria.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la API de herramientas.
 * Expone endpoints CRUD en formato JSON.
 * 
 * Base URL: /api/herramientas
 */
@RestController
@RequestMapping("/api/herramientas")
public class HerramientaController {

    @Autowired
    private IHerramientaService herramientaService;

    /**
     * GET /api/herramientas
     * Lista todas las herramientas.
     * @return 
     */
    @GetMapping
    public ResponseEntity<List<Herramienta>> listarTodas() {
        List<Herramienta> herramientas = herramientaService.getHerramientas();
        return ResponseEntity.ok(herramientas);
    }

    /**
     * GET /api/herramientas/{id}
     * Obtiene una herramienta por su ID.
     * @param id
     * @return 
     */
    @GetMapping("/{id}")
    public ResponseEntity<Herramienta> obtenerPorId(@PathVariable Long id) {
        try {
            Herramienta herramienta = herramientaService.findHerramienta(id);
            return ResponseEntity.ok(herramienta);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

   
    @PostMapping
    public ResponseEntity<Herramienta> crear(@Valid @RequestBody Herramienta herramienta) {
        // Al crear, el ID debe ser null (lo genera la BD)
        herramienta.setId(null);
        herramientaService.saveHerramienta(herramienta);
        return ResponseEntity.status(HttpStatus.CREATED).body(herramienta);
    }

    /**
     * PUT /api/herramientas/{id}
     * Actualiza una herramienta existente.
     * @param id
     * @param herramienta
     * @return 
     */
    @PutMapping("/{id}")
    public ResponseEntity<Herramienta> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Herramienta herramienta) {

        // Verificar que exista
        herramientaService.findHerramienta(id);

        // Asignar el ID de la URL al objeto
        herramienta.setId(id);
        herramientaService.saveHerramienta(herramienta);

        return ResponseEntity.ok(herramienta);
    }

    /**
     * DELETE /api/herramientas/{id}
     * Elimina una herramienta por su ID.
     * @param id
     * @return 
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            herramientaService.deleteHerramienta(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}