package com.ariel.cadena_supermercados.service;

import com.ariel.cadena_supermercados.model.Venta;
import com.ariel.cadena_supermercados.repository.VentaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository ventaRepository;

    @Override
    public List<Venta> getVentas() {
        List<Venta> listaVentas = ventaRepository.findAll();
        return listaVentas;
    }

    @Override
    public void saveVenta(Venta venta) {
        ventaRepository.save(venta);
    }

    @Override
    public void deleteVenta(Long id) {
        ventaRepository.deleteById(id);
    }

    @Override
    public Venta findVenta(Long id) {
        Venta venta = ventaRepository.findById(id).orElse(null);
        return venta;
    }

    @Override
    public void editVenta(Venta venta) {
        Venta existente = this.findVenta(venta.getId());

        if (existente == null) {
            throw new RuntimeException("No se encontró la venta con id: " + venta.getId());
        }

        this.saveVenta(venta);
    }
}