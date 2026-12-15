package com.ariel.ferreteria.web;

import com.ariel.ferreteria.model.Herramienta;
import com.ariel.ferreteria.repository.HerramientaRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HerramientaWebController {

    @Autowired
    private HerramientaRepository herramientaRepository;

    private static final int STOCK_MINIMO = 35;

    // ? M�TODO DE SEGURIDAD: Valida si el usuario est� logueado
    private String validarSesion(HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login"; // Si no est� logueado, lo manda al login
        }
        return null; // Si est� logueado, retorna null (todo OK)
    }

    @GetMapping("/")
    public String mostrarFormulario(Model model, HttpSession session) {
        // Validamos la sesi�n antes de mostrar el formulario de alta
        String error = validarSesion(session);
        if (error != null) return error;
        
        model.addAttribute("herramienta", new Herramienta());
        return "formulario";
    }

    @PostMapping("/procesar")
    public String procesarFormulario(Herramienta herramienta, Model model, HttpSession session) {
        // ? Protegemos la creaci�n/edici�n
        String error = validarSesion(session);
        if (error != null) return error;

        herramientaRepository.save(herramienta);
        
        List<Herramienta> herramientas = herramientaRepository.findAll();
        model.addAttribute("herramientas", herramientas);
        model.addAttribute("herramienta", herramienta);
        
        if (herramienta.getStock()<= STOCK_MINIMO) {
            model.addAttribute("stockDisponible", "ES NECESARIO REPONER");
        } else {
            model.addAttribute("stockDisponible", "No es necesario reponer");
        }
        
        return "listar";
    }

    @GetMapping("/listar")
    public String listarHerramientas(Model model, HttpSession session) {
        // El listado puede ser p�blico, pero si quer�s protegerlo tambi�n, descoment� la l�nea:
        // String error = validarSesion(session); if (error != null) return error;

        List<Herramienta> herramientas = herramientaRepository.findAll();
        
        List<Herramienta> herramientasAReponer = herramientas.stream()
                .filter(h -> h.getStock()<= STOCK_MINIMO)
                .sorted(java.util.Comparator.comparing(Herramienta::getStock))
                .toList();
        
        model.addAttribute("herramientas", herramientas);
        model.addAttribute("herramientasAReponer", herramientasAReponer);
        
        return "listar";
    }

    // ? Si ten�s un m�todo para eliminar, tambi�n debe estar protegido:
    @PostMapping("/eliminar")
    public String eliminarHerramienta(@RequestParam Long id, HttpSession session) {
        String error = validarSesion(session);
        if (error != null) return error;

        herramientaRepository.deleteById(id);
        return "redirect:/listar";
    }
}