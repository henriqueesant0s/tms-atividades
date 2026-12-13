package br.ufu.tms;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Katas {

    public enum Jogada {
        PEDRA, PAPEL, TESOURA
    }

    public static String fizzBuzz(int n) {
        if (n % 15 == 0) return "FizzBuzz";
        if (n % 3 == 0) return "Fizz";
        if (n % 5 == 0) return "Buzz";
        return String.valueOf(n);
    }

    public static String vencedor(Jogada a, Jogada b) {
        if (a == b) {
            return "EMPATE";
        }
        if ((a == Jogada.PEDRA && b == Jogada.TESOURA)
                || (a == Jogada.PAPEL && b == Jogada.PEDRA)
                || (a == Jogada.TESOURA && b == Jogada.PAPEL)) {
            return "A";
        }
        return "B";
    }

    public static String relogioBerlim(int hora, int minuto, int segundo) {
        if (hora < 0 || hora > 23 || minuto < 0 || minuto > 59 || segundo < 0 || segundo > 59) {
            throw new IllegalArgumentException("Horário inválido");
        }
        String lampadaSegundos = (segundo % 2 == 0) ? "Y" : "O";
        String horasCima = "R".repeat(hora / 5) + "O".repeat(4 - hora / 5);
        String horasBaixo = "R".repeat(hora % 5) + "O".repeat(4 - hora % 5);

        StringBuilder minCinco = new StringBuilder();
        for (int i = 1; i <= 11; i++) {
            if (i <= minuto / 5) {
                minCinco.append(i % 3 == 0 ? 'R' : 'Y');
            } else {
                minCinco.append('O');
            }
        }
        String minUm = "Y".repeat(minuto % 5) + "O".repeat(4 - minuto % 5);
        return lampadaSegundos + "\n" + horasCima + "\n" + horasBaixo + "\n" + minCinco + "\n" + minUm;
    }

    public static class ConversorRomanos {
        private static final int[] VALORES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        private static final String[] SIMBOLOS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        public String paraRomano(int numero) {
            if (numero < 1 || numero > 3999) {
                throw new IllegalArgumentException("Número fora do intervalo (1 a 3999)");
            }
            StringBuilder sb = new StringBuilder();
            int restante = numero;
            for (int i = 0; i < VALORES.length; i++) {
                while (restante >= VALORES[i]) {
                    sb.append(SIMBOLOS[i]);
                    restante -= VALORES[i];
                }
            }
            return sb.toString();
        }

        public int paraArabico(String romano) {
            if (romano == null || romano.isBlank()) {
                throw new IllegalArgumentException("Valor romano vazio");
            }
            int total = 0;
            int idx = 0;
            while (idx < romano.length()) {
                boolean achou = false;
                for (int j = 0; j < SIMBOLOS.length; j++) {
                    if (romano.startsWith(SIMBOLOS[j], idx)) {
                        total += VALORES[j];
                        idx += SIMBOLOS[j].length();
                        achou = true;
                        break;
                    }
                }
                if (!achou) {
                    throw new IllegalArgumentException("Símbolo romano inválido");
                }
            }
            if (total < 1 || total > 3999 || !paraRomano(total).equals(romano)) {
                throw new IllegalArgumentException("Formato romano inválido");
            }
            return total;
        }
    }

    public static double checkout(List<String> itens, Map<String, Double> precos,
                                  int qtdPromocao, String itemPromocao, double precoPromocao) {
        Map<String, Integer> contagem = new HashMap<>();
        for (String item : itens) {
            contagem.put(item, contagem.getOrDefault(item, 0) + 1);
        }

        double total = 0.0;
        for (Map.Entry<String, Integer> entry : contagem.entrySet()) {
            String produto = entry.getKey();
            int quantidade = entry.getValue();
            if (!precos.containsKey(produto)) {
                throw new IllegalArgumentException("Produto desconhecido: " + produto);
            }
            if (produto.equals(itemPromocao) && qtdPromocao > 0) {
                int lotes = quantidade / qtdPromocao;
                int avulsos = quantidade % qtdPromocao;
                total += lotes * precoPromocao + avulsos * precos.get(produto);
            } else {
                total += quantidade * precos.get(produto);
            }
        }
        return total;
    }
}
