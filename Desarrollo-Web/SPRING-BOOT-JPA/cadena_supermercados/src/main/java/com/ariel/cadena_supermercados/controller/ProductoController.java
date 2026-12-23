package com.ariel.cadena_supermercados.controller;

import com.ariel.cadena_supermercados.model.Producto;
import com.ariel.cadena_supermercados.exception.ResourceNotFoundException;
import com.ariel.cadena_supermercados.service.IProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private IProductoService productoService;


    @GetMapping
    public ResponseEntity<List<Producto>> listarTodos() {
        List<Producto> productos = productoService.getProductos();
        return ResponseEntity.ok(productos);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        try {
            Producto producto = productoService.findProducto(id);
            if (producto == null) {
                throw new ResourceNotFoundException("No se encontró el producto con id: " + id);
            }
            return ResponseEntity.ok(producto);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto) {
        // Al crear, el ID debe ser null (lo genera la BD)
        producto.setId(null);
        productoService.saveProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(producto);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Producto producto) {


        Producto existente = productoService.findProducto(id);
        if (existente == null) {
            throw new ResourceNotFoundException("No se encontró el producto con id: " + id);
        }

        // Asignar el ID de la URL al objeto
        producto.setId(id);
        productoService.saveProducto(producto); // O también puedes usar productoService.editProducto(producto);

        return ResponseEntity.ok(producto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            Producto existente = productoService.findProducto(id);
            if (existente == null) {
                throw new ResourceNotFoundException("No se encontró el producto con id: " + id);
            }
            productoService.deleteProducto(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

 
}