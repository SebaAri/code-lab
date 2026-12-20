package com.ariel.ferreteria.controller;

import com.ariel.ferreteria.model.Usuario;
import com.ariel.ferreteria.service.IUsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private IUsuarioService usuarioService;

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam String username,
                                @RequestParam String password,
                                HttpSession session,
                                Model model) {
        
        // Validación contra la BD
        if (usuarioService.validarCredenciales(username, password)) {
            Usuario usuario = usuarioService.buscarPorUsername(username).get();
            session.setAttribute("usuarioLogueado", usuario.getNombreUsuario());
            session.setAttribute("usuarioRol", usuario.getRol());
            return "redirect:/bienvenida";
        }

        model.addAttribute("error", "Usuario o contraseña incorrectos");
        return "login";
    }

 @GetMapping("/bienvenida")
public String mostrarBienvenida(HttpSession session, Model model) {
    String usuario = (String) session.getAttribute("usuarioLogueado");
    
    if (usuario == null) {
        return "redirect:/login";
    }
    
    model.addAttribute("usuario", usuario);
    
    // ✅ Pasar la fecha actual desde Java (más seguro)
    model.addAttribute("fechaLogin", 
        java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
        )
    );
    
    return "bienvenida";
}

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}