/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.gastrodesconto.repository;

import br.com.gastrodesconto.model.Restaurante;
import java.util.List;

public interface RestauranteRepository {

    void salvar(Restaurante restaurante);

    List<Restaurante> listarTodos();

    boolean existePorNome(String nome);
}
