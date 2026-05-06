package com.example.users_management_api.repository;

import com.example.users_management_api.infrastructure.ConnectionFactory;
import com.example.users_management_api.model.Usuario;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

    public Usuario cadastrarUsuario(Usuario usuario) throws SQLException {
        String sql = """
                INSERT INTO usuarios (nome, email, senha)
                VALUES (?, ?, ?);
                """;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                usuario.setId(rs.getLong(1));

                return usuario;
            }
        }
        throw new RuntimeException("Erro ao cadastrar usuário!");
    }
}
