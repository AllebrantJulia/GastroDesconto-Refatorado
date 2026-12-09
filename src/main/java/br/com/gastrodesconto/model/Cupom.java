/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.model;

public class Cupom {

    private int id;
    private String restaurante;
    private String validade;
    private String desconto;

    // Construtor para novos cupons
    public Cupom(String restaurante, String validade,
                 String desconto) {
        this(0, restaurante, validade, desconto);
    }

    // Construtor para cupons cadastrados
    public Cupom(int id, String restaurante,
                 String validade, String desconto) {
        this.id = id;
        this.restaurante = restaurante;
        this.validade = validade;
        this.desconto = desconto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(String restaurante) {
        this.restaurante = restaurante;
    }

    public String getValidade() {
        return validade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }

    public String getDesconto() {
        return desconto;
    }

    public void setDesconto(String desconto) {
        this.desconto = desconto;
    }
}