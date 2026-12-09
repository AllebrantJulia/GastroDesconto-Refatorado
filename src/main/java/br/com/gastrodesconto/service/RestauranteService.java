/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.service;

import br.com.gastrodesconto.model.Restaurante;
import br.com.gastrodesconto.repository.RestauranteRepository;
import java.util.List;
import java.util.Objects;
import br.com.gastrodesconto.util.Validador;

public class RestauranteService {

    private final RestauranteRepository repository;

    // Injecao de dependencia pelo construtor
    public RestauranteService(RestauranteRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    public void cadastrar(Restaurante restaurante) {

        validar(restaurante);

        repository.salvar(restaurante);
    }

    public List<Restaurante> listarTodos() {
        return repository.listarTodos();
    }

    private void validar(Restaurante restaurante) {

        if (restaurante == null) {
            throw new IllegalArgumentException(
                    "O restaurante deve ser informado.");
        }

            Validador.validarCampo(restaurante.getNome(), "Nome", 100);
            Validador.validarCampo(restaurante.getEndereco(), "Endereco", 150);
            Validador.validarCampo(restaurante.getCategoria(), "Categoria", 100);
            Validador.validarCampo(restaurante.getTelefone(), "Telefone", 20);
    }
}
