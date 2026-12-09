/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.service;

import br.com.gastrodesconto.model.Usuario;
import br.com.gastrodesconto.repository.UsuarioRepository;
import java.util.Objects;
import br.com.gastrodesconto.util.Validador;
import br.com.gastrodesconto.util.SenhaUtil;

public class UsuarioService {

    private final UsuarioRepository repository;

    // Injecao de dependencia pelo construtor
    public UsuarioService(UsuarioRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    public void cadastrar(Usuario usuario) {

        validar(usuario);

        if (repository.existePorEmail(usuario.getEmail())) {
            throw new IllegalArgumentException(
                    "Este e-mail ja esta cadastrado.");
        }

        // Gera o hash da senha antes de salvar no banco
        usuario.setSenha(SenhaUtil.gerarHash(usuario.getSenha()));

        repository.salvar(usuario);
    }

    private void validar(Usuario usuario) {

        if (usuario == null) {
            throw new IllegalArgumentException(
                    "O usuario deve ser informado.");
        }

            Validador.validarCampo(usuario.getNome(), "Nome", 100);
            Validador.validarCampo(usuario.getEmail(), "E-mail", 100);
            Validador.validarCampo(usuario.getSenha(), "Senha", 100);
            Validador.validarCampo(usuario.getTipo(), "Tipo", 50);
            
            
        if (!usuario.getEmail().matches(
                "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException(
                    "Informe um e-mail valido.");
        }
    }
}
