/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.service;

import br.com.gastrodesconto.model.Cupom;
import br.com.gastrodesconto.model.Restaurante;
import br.com.gastrodesconto.repository.CupomRepository;
import br.com.gastrodesconto.repository.RestauranteRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários da classe CupomService.
 * Projeto Integrador - Etapa 7.
 *
 * @author Ana Júlia Allebrant
 */
public class CupomServiceTest {

    private CupomService service;

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu");

    @BeforeEach
    void prepararTeste() {

        // Repositório simulado de cupons
        CupomRepository cupomRepository = new CupomRepository() {

            @Override
            public void salvar(Cupom cupom) {
                throw new UnsupportedOperationException();
            }

            @Override
            public List<Cupom> listarTodos() {
                throw new UnsupportedOperationException();
            }
        };

        // Repositório simulado de restaurantes
        RestauranteRepository restauranteRepository =
                new RestauranteRepository() {

            @Override
            public void salvar(Restaurante restaurante) {
                throw new UnsupportedOperationException();
            }

            @Override
            public List<Restaurante> listarTodos() {
                throw new UnsupportedOperationException();
            }

            @Override
            public boolean existePorNome(String nome) {
                throw new UnsupportedOperationException();
            }
        };

        service = new CupomService(
                cupomRepository,
                restauranteRepository
        );
    }

    @Test
    @DisplayName("Teste 07 - Cupom com validade futura")
    void deveAceitarCupomComValidadeFutura() {

        String validade = LocalDate.now()
                .plusDays(30)
                .format(FORMATO_DATA);

        Cupom cupom = new Cupom(
                "Restaurante Teste", validade, "20%");

        assertTrue(service.estaValido(cupom));
    }

    @Test
    @DisplayName("Teste 08 - Cupom com validade no dia atual")
    void deveAceitarCupomComValidadeHoje() {

        String validade = LocalDate.now()
                .format(FORMATO_DATA);

        Cupom cupom = new Cupom(
                "Restaurante Teste", validade, "20%");

        assertTrue(service.estaValido(cupom));
    }

    @Test
    @DisplayName("Teste 09 - Cupom vencido")
    void deveRejeitarCupomVencido() {

        String validade = LocalDate.now()
                .minusDays(1)
                .format(FORMATO_DATA);

        Cupom cupom = new Cupom(
                "Restaurante Teste", validade, "20%");

        assertFalse(service.estaValido(cupom));
    }

    @Test
    @DisplayName("Teste 10 - Cupom com data inexistente")
    void deveRejeitarDataInexistente() {

        Cupom cupom = new Cupom(
                "Restaurante Teste", "31/02/2099", "20%");

        assertFalse(service.estaValido(cupom));
    }

    @Test
    @DisplayName("Teste 11 - Cupom com formato de data incorreto")
    void deveRejeitarFormatoIncorreto() {

        Cupom cupom = new Cupom(
                "Restaurante Teste", "2099-12-31", "20%");

        assertFalse(service.estaValido(cupom));
    }

    @Test
    @DisplayName("Teste 12 - Cupom com validade nula")
    void deveRejeitarValidadeNula() {

        Cupom cupom = new Cupom(
                "Restaurante Teste", null, "20%");

        assertFalse(service.estaValido(cupom));
    }

    @Test
    @DisplayName("Teste 13 - Cupom nulo")
    void deveRejeitarCupomNulo() {

        assertFalse(service.estaValido(null));
    }
}
