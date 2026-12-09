/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.dao;

import br.com.gastrodesconto.conexao.Conexao;
import br.com.gastrodesconto.exception.PersistenciaException;
import br.com.gastrodesconto.model.Usuario;
import br.com.gastrodesconto.repository.UsuarioRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO implements UsuarioRepository {

    @Override
    public void salvar(Usuario usuario) {

        String sql = "INSERT INTO usuario "
                + "(nome, email, senha, tipo) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, usuario.getTipo());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao cadastrar usuario.", e);
        }
    }

    @Override
    public boolean existePorEmail(String email) {

        String sql = "SELECT 1 FROM usuario "
                + "WHERE email = ? LIMIT 1";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao consultar usuario.", e);
        }
    }
}
