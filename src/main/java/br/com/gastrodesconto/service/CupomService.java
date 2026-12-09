/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package br.com.gastrodesconto.service;

import br.com.gastrodesconto.model.Cupom;
import br.com.gastrodesconto.repository.CupomRepository;
import br.com.gastrodesconto.repository.RestauranteRepository;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Objects;
import br.com.gastrodesconto.util.Validador;

public class CupomService {

    private final CupomRepository repository;
    private final RestauranteRepository restauranteRepository;

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    // Injecao de dependencias pelo construtor
    public CupomService(CupomRepository repository,
                        RestauranteRepository restauranteRepository) {

        this.repository = Objects.requireNonNull(repository);
        this.restauranteRepository =
                Objects.requireNonNull(restauranteRepository);
    }

    public void cadastrar(Cupom cupom) {

        validar(cupom);

        if (!restauranteRepository.existePorNome(
                cupom.getRestaurante())) {

            throw new IllegalArgumentException(
                    "O restaurante informado nao esta cadastrado.");
        }

        repository.salvar(cupom);
    }

    public List<Cupom> listarTodos() {
        return repository.listarTodos();
    }

    public List<Cupom> listarDisponiveis() {

        return repository.listarTodos()
                .stream()
                .filter(this::estaValido)
                .toList();
    }

    public boolean estaValido(Cupom cupom) {

        if (cupom == null || cupom.getValidade() == null) {
            return false;
        }

        try {
            LocalDate validade = LocalDate.parse(
                    cupom.getValidade(), FORMATO_DATA);

            return !validade.isBefore(LocalDate.now());

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private void validar(Cupom cupom) {

        if (cupom == null) {
            throw new IllegalArgumentException(
                    "O cupom deve ser informado.");
        }

            Validador.validarCampo(
                    cupom.getRestaurante(), "Restaurante", 100);

        if (!estaValido(cupom)) {
            throw new IllegalArgumentException(
                    "Informe uma data valida e nao vencida "
                    + "no formato dd/MM/aaaa.");
        }

        if (cupom.getDesconto() == null
                || !cupom.getDesconto().matches("[0-9]{1,3}%")) {

            throw new IllegalArgumentException(
                    "Informe o desconto no formato percentual. "
                    + "Exemplo: 20%.");
        }

        int desconto = Integer.parseInt(
                cupom.getDesconto().replace("%", ""));

        if (desconto < 1 || desconto > 100) {
            throw new IllegalArgumentException(
                    "O desconto deve estar entre 1% e 100%.");
        }
    }
}

