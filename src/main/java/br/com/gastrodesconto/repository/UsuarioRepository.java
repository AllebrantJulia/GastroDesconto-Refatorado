/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.gastrodesconto.repository;

import br.com.gastrodesconto.model.Usuario;

public interface UsuarioRepository {

    void salvar(Usuario usuario);

    boolean existePorEmail(String email);
}