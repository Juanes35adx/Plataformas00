package com.example.demo.service;

import com.example.demo.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();

    public List<Usuario> listar() {
        return usuarios;
    }

    public Usuario obtener(Long id) {
        return usuarios.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Usuario crear(Usuario usuario) {
        usuarios.add(usuario);
        return usuario;
    }

    public Usuario actualizar(Long id, Usuario usuario) {
        // lógica de actualización
        return usuario;
    }

    public void eliminar(Long id) {
        usuarios.removeIf(u -> u.getId().equals(id));
    }
}