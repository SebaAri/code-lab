package com.ariel.cadena_supermercados.service;

import com.ariel.cadena_supermercados.model.Sucursal;
import java.util.List;

public interface ISucursalService {
    List<Sucursal> getSucursales();
    Sucursal saveSucursal(Sucursal sucursal);                    // ✅ Ahora retorna Sucursal
    void deleteSucursal(Long id);
    Sucursal findSucursal(Long id);
    Sucursal editSucursal(Long id, Sucursal sucursalActualizada); // ✅ Ahora recibe el ID separado
}