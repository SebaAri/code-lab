package com.ariel.cadena_supermercados.service;

import com.ariel.cadena_supermercados.model.Producto;
import com.ariel.cadena_supermercados.repository.ProductoRepository;
import java.util.List;

import com.ariel.cadena_supermercados.service.IProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ProductoService implements IProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public List<Producto> getProductos() {
        List<Producto> listaProductos = productoRepository.findAll();
        return listaProductos;
    }

    @Override
    public void saveProducto(Producto producto) {
        productoRepository.save(producto);
    }
    @Override
    public void deleteProducto(Long id) {
        productoRepository.deleteById(id);
    }
    @Override
    public Producto findProducto(Long id) {

        Producto producto = productoRepository.findById(id).orElse(null);
        return producto;
    }
    @Override
    public void editProducto(Producto producto) {
        Producto existente = this.findProducto(producto.getId());

        if (existente == null) {
            throw new RuntimeException("No se encontró el producto con id: " + producto.getId());
        }

        this.saveProducto(producto);
    }


}