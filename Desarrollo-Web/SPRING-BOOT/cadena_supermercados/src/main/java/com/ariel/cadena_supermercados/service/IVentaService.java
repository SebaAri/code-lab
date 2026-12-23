package com.ariel.cadena_supermercados.service;

import com.ariel.cadena_supermercados.model.Venta;
import java.util.List;

public interface IVentaService {
    List<Venta> getVentas();
    void saveVenta(Venta venta);
    void deleteVenta(Long id);
    Venta findVenta(Long id);
    void editVenta(Venta venta);
}