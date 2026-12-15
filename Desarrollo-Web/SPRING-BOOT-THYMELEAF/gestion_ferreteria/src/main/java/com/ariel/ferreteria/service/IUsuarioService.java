package com.ariel.ferreteria.service;

import com.ariel.ferreteria.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface IUsuarioService {
    List<Usuario> listarTodos();
    Optional<Usuario> buscarPorUsername(String username);
    Usuario guardar(Usuario usuario);
    boolean validarCredenciales(String username, String password);
}