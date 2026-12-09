/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários da classe Validador.
 * Projeto Integrador - Etapa 7.
 *
 * @author Ana Júlia Allebrant
 */
public class ValidadorTest {

    @Test
    @DisplayName("Teste 01 - Campo preenchido corretamente")
    void deveAceitarCampoValido() {

        assertDoesNotThrow(() ->
                Validador.validarCampo("Restaurante Teste", "Nome", 100));
    }

    @Test
    @DisplayName("Teste 02 - Campo vazio")
    void deveRejeitarCampoVazio() {

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> Validador.validarCampo("", "Nome", 100)
        );

        assertEquals("Nome deve ser informado.", excecao.getMessage());
    }

    @Test
    @DisplayName("Teste 03 - Campo nulo")
    void deveRejeitarCampoNulo() {

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> Validador.validarCampo(null, "Nome", 100)
        );

        assertEquals("Nome deve ser informado.", excecao.getMessage());
    }

    @Test
    @DisplayName("Teste 04 - Campo contendo apenas espaços")
    void deveRejeitarCampoComEspacos() {

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> Validador.validarCampo("   ", "Nome", 100)
        );

        assertEquals("Nome deve ser informado.", excecao.getMessage());
    }

    @Test
    @DisplayName("Teste 05 - Campo acima do tamanho permitido")
    void deveRejeitarCampoAcimaDoLimite() {

        String valor = "A".repeat(101);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> Validador.validarCampo(valor, "Nome", 100)
        );

        assertEquals(
                "Nome deve possuir no maximo 100 caracteres.",
                excecao.getMessage()
        );
    }

    @Test
    @DisplayName("Teste 06 - Campo com tamanho máximo permitido")
    void deveAceitarCampoNoLimite() {

        String valor = "A".repeat(100);

        assertDoesNotThrow(() ->
                Validador.validarCampo(valor, "Nome", 100));
    }
}
