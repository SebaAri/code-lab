package com.ariel.ferreteria.service;

import com.ariel.ferreteria.model.Usuario;
import com.ariel.ferreteria.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements IUsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // ✅ Encoder de BCrypt (contraseñas cifradas)
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorUsername(String username) {
        return usuarioRepository.findByNombreUsuario(username);
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        // Si es un usuario nuevo, encriptamos la contraseña
        if (usuario.getId() == null) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        return usuarioRepository.save(usuario);
    }

    @Override
    public boolean validarCredenciales(String username, String password) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByNombreUsuario(username);
        
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            // ✅ BCrypt compara el hash guardado con la contraseña en texto plano
            return passwordEncoder.matches(password, usuario.getPassword()) 
                   && usuario.getActivo();
        }
        return false;
    }
}