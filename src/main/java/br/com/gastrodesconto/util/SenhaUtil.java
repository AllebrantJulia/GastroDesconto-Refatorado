/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gastrodesconto.util;

import org.mindrot.jbcrypt.BCrypt;

public final class SenhaUtil {

    private SenhaUtil() {
    }

    public static String gerarHash(String senha) {

        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException(
                    "A senha deve ser informada.");
        }

        if (senha.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException(
                    "A senha excede o limite de 72 bytes.");
        }

        return BCrypt.hashpw(senha, BCrypt.gensalt(12));
    }

    public static boolean verificarSenha(String senha,
                                         String hash) {

        if (senha == null || hash == null) {
            return false;
        }

        if (senha.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            return false;
        }

        try {
            return BCrypt.checkpw(senha, hash);

        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
