package com.ariel.ferreteria.model;

import com.ariel.ferreteria.service.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private IUsuarioService usuarioService;

    @Override
    public void run(String... args) {
        // Solo carga usuarios si la tabla está vacía
        if (usuarioService.listarTodos().isEmpty()) {
            
            Usuario admin = new Usuario();
            admin.setNombreUsuario("admin");
            admin.setPassword("admin123");  // ← se encripta automáticamente en guardar()
            admin.setNombreCompleto("Ariel Roberto Sebastian");
            admin.setRol("ADMIN");
            admin.setActivo(true);
            usuarioService.guardar(admin);

            Usuario user = new Usuario();
            user.setNombreUsuario("usuario");
            user.setPassword("user123");
            user.setNombreCompleto("Usuario Demo");
            user.setRol("USER");
            user.setActivo(true);
            usuarioService.guardar(user);

            System.out.println("✅ Usuarios iniciales cargados en la BD");
        }
    }
}