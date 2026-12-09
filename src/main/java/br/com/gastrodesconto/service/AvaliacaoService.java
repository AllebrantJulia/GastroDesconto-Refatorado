/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.service;

import br.com.gastrodesconto.model.Avaliacao;
import br.com.gastrodesconto.repository.AvaliacaoRepository;
import br.com.gastrodesconto.repository.RestauranteRepository;
import java.util.Objects;
import br.com.gastrodesconto.util.Validador;

public class AvaliacaoService {

    private final AvaliacaoRepository repository;
    private final RestauranteRepository restauranteRepository;

    // Injecao de dependencias pelo construtor
    public AvaliacaoService(AvaliacaoRepository repository,
                            RestauranteRepository restauranteRepository) {

        this.repository = Objects.requireNonNull(repository);
        this.restauranteRepository =
                Objects.requireNonNull(restauranteRepository);
    }

    public void cadastrar(Avaliacao avaliacao) {

        validar(avaliacao);

        if (!restauranteRepository.existePorNome(
                avaliacao.getRestaurante())) {

            throw new IllegalArgumentException(
                    "O restaurante informado nao esta cadastrado.");
        }

        repository.salvar(avaliacao);
    }

    private void validar(Avaliacao avaliacao) {

       if (avaliacao == null) {
           throw new IllegalArgumentException(
                   "A avaliacao deve ser informada.");
       }

       Validador.validarCampo(
               avaliacao.getRestaurante(), "Restaurante", 100);

       if (avaliacao.getNota() < 1
               || avaliacao.getNota() > 5) {

           throw new IllegalArgumentException(
                   "A nota deve estar entre 1 e 5.");
           }
       }
}
