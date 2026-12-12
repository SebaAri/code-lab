package com.ariel.ferreteria.web;

import com.ariel.ferreteria.model.Herramienta;
import com.ariel.ferreteria.repository.HerramientaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class HerramientaWebController {

    @Autowired
    private HerramientaRepository herramientaRepository;  // ← Inyección

    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        model.addAttribute("herramienta", new Herramienta());
        return "formulario";
    }

    @PostMapping("/procesar")
    public String procesarFormulario(Herramienta herramienta, Model model) {
        herramientaRepository.save(herramienta);  // ← Guardar en BD
        
        model.addAttribute("herramienta", herramienta);
        
        if (herramienta.getCantidadDisponibleStock() <= 35) {
            model.addAttribute("stockDisponible", "ES NECESARIO REPONER");
        } else {
            model.addAttribute("stockDisponible", "No es necesario reponer");
        }
        
        return "listar";
    }

    @GetMapping("/listar")
    public String listarHerramientas(Model model) {
        List<Herramienta> herramientas = herramientaRepository.findAll();  // ← Usar la instancia
        model.addAttribute("herramientas", herramientas);
        return "listar";
    }
}