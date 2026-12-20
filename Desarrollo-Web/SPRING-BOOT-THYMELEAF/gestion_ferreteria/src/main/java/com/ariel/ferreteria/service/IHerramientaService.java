package com.ariel.ferreteria.service;

import com.ariel.ferreteria.model.Herramienta;
import java.util.List;

public interface IHerramientaService {
    List<Herramienta> getHerramientas();
    void saveHerramienta(Herramienta herramienta);
    void deleteHerramienta(Long id);
    Herramienta findHerramienta(Long id);
    void editHerramienta(Herramienta herramienta);  // ✅ Esta firma
}