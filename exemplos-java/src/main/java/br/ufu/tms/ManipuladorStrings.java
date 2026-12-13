package br.ufu.tms;

import java.util.Locale;

public class ManipuladorStrings {
    public String inverter(String texto) {
        if (texto == null) {
            throw new NullPointerException("texto nulo");
        }
        return new StringBuilder(texto).reverse().toString();
    }

    public int contar(String texto, char caractere) {
        if (texto == null) {
            throw new NullPointerException("texto nulo");
        }
        int total = 0;
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == caractere) {
                total++;
            }
        }
        return total;
    }

    public boolean palindromo(String texto) {
        if (texto == null) {
            throw new NullPointerException("texto nulo");
        }
        String limpo = texto.toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{N}]", "");
        String invertido = new StringBuilder(limpo).reverse().toString();
        return limpo.equals(invertido);
    }

    public String maiusculas(String texto) {
        if (texto == null) {
            throw new NullPointerException("texto nulo");
        }
        return texto.toUpperCase(Locale.ROOT);
    }

    public String minusculas(String texto) {
        if (texto == null) {
            throw new NullPointerException("texto nulo");
        }
        return texto.toLowerCase(Locale.ROOT);
    }
}
