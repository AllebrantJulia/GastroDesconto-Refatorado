/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.gastrodesconto.repository;

import br.com.gastrodesconto.model.Cupom;
import java.util.List;

public interface CupomRepository {

    void salvar(Cupom cupom);

    List<Cupom> listarTodos();
}
