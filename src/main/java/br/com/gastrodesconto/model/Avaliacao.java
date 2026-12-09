/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.model;

public class Avaliacao {

    private int id;
    private String restaurante;
    private int nota;
    private String comentario;

    // Construtor para novas avaliacoes
    public Avaliacao(String restaurante, int nota,
                     String comentario) {
        this(0, restaurante, nota, comentario);
    }

    // Construtor para avaliacoes cadastradas
    public Avaliacao(int id, String restaurante,
                     int nota, String comentario) {
        this.id = id;
        this.restaurante = restaurante;
        this.nota = nota;
        this.comentario = comentario;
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

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}
