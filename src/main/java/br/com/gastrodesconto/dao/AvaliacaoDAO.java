/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.dao;

import br.com.gastrodesconto.conexao.Conexao;
import br.com.gastrodesconto.exception.PersistenciaException;
import br.com.gastrodesconto.model.Avaliacao;
import br.com.gastrodesconto.repository.AvaliacaoRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AvaliacaoDAO implements AvaliacaoRepository {

    @Override
    public void salvar(Avaliacao avaliacao) {

        String sql = "INSERT INTO avaliacao "
                + "(restaurante, nota, comentario) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, avaliacao.getRestaurante());
            stmt.setInt(2, avaliacao.getNota());
            stmt.setString(3, avaliacao.getComentario());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao cadastrar avaliacao.", e);
        }
    }
}
