package com.example.users_management_api.service;

import com.example.users_management_api.model.Usuario;
import com.example.users_management_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrarUsuario(Usuario usuario) throws SQLException {
        usuarioRepository.cadastrarUsuario(usuario);

        return usuario;
    }
}
