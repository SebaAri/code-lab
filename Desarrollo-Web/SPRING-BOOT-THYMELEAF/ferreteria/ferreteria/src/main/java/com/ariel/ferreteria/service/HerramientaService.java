
package com.ariel.ferreteria.service;

import com.ariel.ferreteria.model.Herramienta;
import com.ariel.ferreteria.repository.HerramientaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HerramientaService implements IHerramientaService{
    
    @Autowired
    private HerramientaRepository herramientaRepository;

  @Override
public List<Herramienta> getHerramientas() {
    List<Herramienta> listaHerramientas = herramientaRepository.findAll();
    return listaHerramientas;
}

 @Override
public void saveHerramienta(Herramienta herramienta) {
    herramientaRepository.save(herramienta);
}
@Override
public void deleteHerramienta(Long id) {
    herramientaRepository.deleteById(id);
}
@Override
public Herramienta findHerramienta(Long id) {
    //acá si no encuentra la herramienta, devuelvo null por eso va el orElse
    Herramienta herramienta = herramientaRepository.findById(id).orElse(null);
    return herramienta;
}
@Override
public void editHerramienta(Herramienta herramienta) {
    Herramienta existente = this.findHerramienta(herramienta.getId());

    if (existente == null) {
        throw new RuntimeException("No se encontró la herramienta con id: " + herramienta.getId());
    }

    this.saveHerramienta(herramienta);
}

    
}
