/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.conexao;

import br.com.gastrodesconto.exception.PersistenciaException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/gastrodesconto";

    private static final String USUARIO =
            System.getenv().getOrDefault("DB_USUARIO", "root");

    private static final String SENHA =
            System.getenv().getOrDefault("DB_SENHA", "");

    private Conexao() {
    }

    public static Connection conectar() {

        try {
            return DriverManager.getConnection(
                    URL, USUARIO, SENHA);

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao conectar ao banco de dados.", e);
        }
    }
}
