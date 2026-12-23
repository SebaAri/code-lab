package com.ariel.cadena_supermercados.service;

import com.ariel.cadena_supermercados.model.Producto;
import java.util.List;

public interface IProductoService {

    List<Producto> getProductos();

    void saveProducto(Producto producto);

    void deleteProducto(Long id);

    Producto findProducto(Long id);

    void editProducto(Producto producto);

}