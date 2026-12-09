/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.dao;

import br.com.gastrodesconto.conexao.Conexao;
import br.com.gastrodesconto.exception.PersistenciaException;
import br.com.gastrodesconto.model.Restaurante;
import br.com.gastrodesconto.repository.RestauranteRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RestauranteDAO implements RestauranteRepository {

    @Override
    public void salvar(Restaurante restaurante) {

        String sql = "INSERT INTO restaurante "
                + "(nome, endereco, categoria, telefone) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, restaurante.getNome());
            stmt.setString(2, restaurante.getEndereco());
            stmt.setString(3, restaurante.getCategoria());
            stmt.setString(4, restaurante.getTelefone());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao cadastrar restaurante.", e);
        }
    }

    @Override
    public List<Restaurante> listarTodos() {

        List<Restaurante> restaurantes = new ArrayList<>();

        String sql = "SELECT id, nome, endereco, "
                + "categoria, telefone FROM restaurante";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

            Restaurante restaurante = new Restaurante(
            rs.getInt("id"),
            rs.getString("nome"),
            rs.getString("endereco"),
            rs.getString("categoria"),
            rs.getString("telefone")
    );

                restaurantes.add(restaurante);
            }

            return restaurantes;

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao listar restaurantes.", e);
        }
    }

    @Override
    public boolean existePorNome(String nome) {

        String sql = "SELECT 1 FROM restaurante "
                + "WHERE nome = ? LIMIT 1";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao consultar restaurante.", e);
        }
    }
}
