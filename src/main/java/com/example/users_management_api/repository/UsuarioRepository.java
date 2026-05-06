package com.example.users_management_api.repository;

import com.example.users_management_api.model.Usuario;

import java.sql.SQLException;

public interface UsuarioRepository {

    Usuario cadastrarUsuario(Usuario usuario) throws SQLException;
}
