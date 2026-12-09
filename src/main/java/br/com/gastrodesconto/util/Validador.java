/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.util;

public final class Validador {

    private Validador() {
    }

    public static void validarCampo(String valor, String campo,
                                    int tamanhoMaximo) {

        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(
                    campo + " deve ser informado.");
        }

        if (valor.length() > tamanhoMaximo) {
            throw new IllegalArgumentException(
                    campo + " deve possuir no maximo "
                    + tamanhoMaximo + " caracteres.");
        }
    }
}
