package com.ariel.cadena_supermercados.service;

import com.ariel.cadena_supermercados.exception.ResourceNotFoundException;
import com.ariel.cadena_supermercados.model.Sucursal;
import com.ariel.cadena_supermercados.repository.SucursalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService implements ISucursalService {

    private final SucursalRepository sucursalRepository;

    // ✅ Inyección por constructor (mejor práctica)
    public SucursalService(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    @Override
    public List<Sucursal> getSucursales() {
        return sucursalRepository.findAll();
    }

    @Override
    public Sucursal saveSucursal(Sucursal sucursal) {
        // ✅ Retorna el objeto guardado (con el ID generado si es nuevo)
        return sucursalRepository.save(sucursal);
    }

    @Override
    public void deleteSucursal(Long id) {
        // ✅ Valida que exista antes de borrar
        if (!sucursalRepository.existsById(id)) {
            throw new ResourceNotFoundException("Sucursal no encontrada con id: " + id);
        }
        sucursalRepository.deleteById(id);
    }

    @Override
    public Sucursal findSucursal(Long id) {
        // ✅ Lanza excepción en lugar de retornar null
        return sucursalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrada con id: " + id));
    }

    @Override
    public Sucursal editSucursal(Long id, Sucursal sucursalActualizada) {
        // ✅ Busca la existente (lanza excepción si no existe)
        Sucursal existente = findSucursal(id);

        // ✅ Actualiza solo los campos, no sobrescribe con null
        existente.setNombre(sucursalActualizada.getNombre());
        existente.setDireccion(sucursalActualizada.getDireccion());
        existente.setCiudad(sucursalActualizada.getCiudad());
        existente.setTelefono(sucursalActualizada.getTelefono());
        existente.setGerente(sucursalActualizada.getGerente());

        return sucursalRepository.save(existente);
    }
}