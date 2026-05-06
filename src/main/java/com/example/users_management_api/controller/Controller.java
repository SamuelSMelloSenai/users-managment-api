package com.example.users_management_api.controller;

import com.example.users_management_api.model.Usuario;
import com.example.users_management_api.repository.UsuarioRepository;
import com.example.users_management_api.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@RestController
@RequestMapping("/usuarios")
public class Controller {

    private final UsuarioService usuarioService;

    public Controller(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public Usuario cadastrarUsuario (@RequestBody Usuario usuario) {
        try {
            usuarioService.cadastrarUsuario(usuario);
            return usuario;
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
