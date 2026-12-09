/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.dao;

import br.com.gastrodesconto.conexao.Conexao;
import br.com.gastrodesconto.exception.PersistenciaException;
import br.com.gastrodesconto.model.Cupom;
import br.com.gastrodesconto.repository.CupomRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CupomDAO implements CupomRepository {

    @Override
    public void salvar(Cupom cupom) {

        String sql = "INSERT INTO cupom "
                + "(restaurante, validade, desconto) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cupom.getRestaurante());
            stmt.setString(2, cupom.getValidade());
            stmt.setString(3, cupom.getDesconto());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao cadastrar cupom.", e);
        }
    }

    @Override
    public List<Cupom> listarTodos() {

        List<Cupom> cupons = new ArrayList<>();

        String sql = "SELECT id, restaurante, "
                + "validade, desconto FROM cupom";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Cupom cupom = new Cupom(
                        rs.getInt("id"),
                        rs.getString("restaurante"),
                        rs.getString("validade"),
                        rs.getString("desconto")
                );

                cupons.add(cupom);
            }

            return cupons;

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao listar cupons.", e);
        }
    }
}
