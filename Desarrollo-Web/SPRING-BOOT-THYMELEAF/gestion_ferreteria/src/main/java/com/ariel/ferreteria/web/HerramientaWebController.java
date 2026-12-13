package com.ariel.ferreteria.web;

import com.ariel.ferreteria.model.Herramienta;
import com.ariel.ferreteria.repository.HerramientaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class HerramientaWebController {

    @Autowired
    private HerramientaRepository herramientaRepository;

    private static final int STOCK_MINIMO = 35;

    @GetMapping("/") 
    public String mostrarFormulario(Model model) {
        model.addAttribute("herramienta", new Herramienta());
        return "formulario";
    }
    
    @GetMapping("/listar")
    public String listarHerramientas(Model model) {
        // 1. Obtener la lista completa
        List<Herramienta> herramientas = herramientaRepository.findAll();
        
        // 2. Filtrar las que necesitan reposición (ordenadas por stock ascendente)
        List<Herramienta> herramientasAReponer = herramientas.stream()
                .filter(h -> h.getStock() <= STOCK_MINIMO)
                .sorted(Comparator.comparing(Herramienta::getStock))
                .collect(Collectors.toList());
        
        // 3. Pasar ambas listas al modelo
        model.addAttribute("herramientas", herramientas);
        model.addAttribute("herramientasAReponer", herramientasAReponer);
        
        return "listar";
    }

    @PostMapping("/procesar")
    public String procesarFormulario(Herramienta herramienta, Model model) {
        // 1. Guardar en BD
        herramientaRepository.save(herramienta);
        
        // 2. Obtener la lista completa actualizada
        List<Herramienta> herramientas = herramientaRepository.findAll();
        model.addAttribute("herramientas", herramientas);
        
        // 3. Pasar el objeto individual para mostrar sus datos
        model.addAttribute("herramienta", herramienta);
        
        // 4. Lógica de stock
        if (herramienta.getStock() <= STOCK_MINIMO) {
            model.addAttribute("stockDisponible", "ES NECESARIO REPONER");
        } else {
            model.addAttribute("stockDisponible", "No es necesario reponer");
        }
        
        return "listar";
    }
}