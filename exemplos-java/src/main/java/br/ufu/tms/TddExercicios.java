package br.ufu.tms;

import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class TddExercicios {

    public static class Voo {
        private final String codigo;
        private final int limite;
        private final Set<String> passageiros = new HashSet<>();

        public Voo(String codigo, int limite) {
            if (limite <= 0) {
                throw new IllegalArgumentException("Limite inválido");
            }
            this.codigo = codigo;
            this.limite = limite;
        }

        public void adicionar(String passageiro) {
            if (passageiro == null || passageiro.isBlank()) {
                throw new IllegalArgumentException("Passageiro inválido");
            }
            if (passageiros.contains(passageiro)) {
                throw new IllegalArgumentException("Passageiro duplicado");
            }
            if (passageiros.size() >= limite) {
                throw new IllegalStateException("Voo lotado");
            }
            passageiros.add(passageiro);
        }

        public int ocupacao() {
            return passageiros.size();
        }

        public String getCodigo() {
            return codigo;
        }
    }

    public static class ValidadorSenha {
        public boolean valida(String senha) {
            if (senha == null || senha.length() < 8) {
                return false;
            }
            boolean temMaiuscula = false;
            boolean temMinuscula = false;
            boolean temNumero = false;
            boolean temEspecial = false;

            for (char c : senha.toCharArray()) {
                if (Character.isWhitespace(c)) {
                    return false;
                } else if (Character.isUpperCase(c)) {
                    temMaiuscula = true;
                } else if (Character.isLowerCase(c)) {
                    temMinuscula = true;
                } else if (Character.isDigit(c)) {
                    temNumero = true;
                } else {
                    temEspecial = true;
                }
            }
            return temMaiuscula && temMinuscula && temNumero && temEspecial;
        }
    }

    public static class ConversorMoeda {
        private final Map<String, Double> taxasParaUsd;

        public ConversorMoeda(Map<String, Double> taxasParaUsd) {
            this.taxasParaUsd = new HashMap<>(taxasParaUsd);
        }

        public double converter(double valor, String origem, String destino) {
            Double taxaOrigem = taxasParaUsd.get(origem);
            Double taxaDestino = taxasParaUsd.get(destino);
            if (taxaOrigem == null || taxaDestino == null || taxaOrigem <= 0 || taxaDestino <= 0) {
                throw new IllegalArgumentException("Moeda ou taxa inválida");
            }
            return valor * taxaOrigem / taxaDestino;
        }

        public static String nomeMoeda(String codigo) {
            return Currency.getInstance(codigo).getDisplayName(Locale.forLanguageTag("pt-BR"));
        }
    }

    public static class ConversorUnidades {
        private static final Map<String, Double> COMPRIMENTO = Map.of(
                "m", 1.0,
                "km", 1000.0,
                "cm", 0.01,
                "mi", 1609.344,
                "in", 0.0254
        );

        private static final Map<String, Double> PESO = Map.of(
                "g", 0.001,
                "kg", 1.0,
                "lb", 0.45359237,
                "oz", 0.028349523125
        );

        public double converter(double valor, String origem, String destino, String categoria) {
            if ("comprimento".equals(categoria)) {
                return converterPorFator(valor, origem, destino, COMPRIMENTO);
            }
            if ("peso".equals(categoria)) {
                return converterPorFator(valor, origem, destino, PESO);
            }
            if ("temperatura".equals(categoria)) {
                return converterTemperatura(valor, origem, destino);
            }
            throw new IllegalArgumentException("Categoria desconhecida");
        }

        private double converterPorFator(double valor, String origem, String destino, Map<String, Double> fatores) {
            if (!fatores.containsKey(origem) || !fatores.containsKey(destino)) {
                throw new IllegalArgumentException("Unidade incompatível");
            }
            return valor * fatores.get(origem) / fatores.get(destino);
        }

        private double converterTemperatura(double valor, String origem, String destino) {
            double celsius;
            if ("C".equals(origem)) {
                celsius = valor;
            } else if ("F".equals(origem)) {
                celsius = (valor - 32.0) * 5.0 / 9.0;
            } else if ("K".equals(origem)) {
                celsius = valor - 273.15;
            } else {
                throw new IllegalArgumentException("Unidade desconhecida");
            }

            if ("C".equals(destino)) return celsius;
            if ("F".equals(destino)) return celsius * 9.0 / 5.0 + 32.0;
            if ("K".equals(destino)) return celsius + 273.15;
            throw new IllegalArgumentException("Unidade desconhecida");
        }
    }

    public static class JogoDaVelha {
        private final char[] tabuleiro = new char[9];
        private char vez = 'X';
        private char vencedor = ' ';
        private boolean empate = false;

        public char getVencedor() {
            return vencedor;
        }

        public boolean isEmpate() {
            return empate;
        }

        public void jogar(int linha, int coluna) {
            if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) {
                throw new IllegalArgumentException("Posição fora do tabuleiro");
            }
            int pos = linha * 3 + coluna;
            if (tabuleiro[pos] != 0 || vencedor != ' ' || empate) {
                throw new IllegalArgumentException("Jogada inválida");
            }

            tabuleiro[pos] = vez;
            if (checarVitoria(vez)) {
                vencedor = vez;
            } else if (tabuleiroCheio()) {
                empate = true;
            } else {
                vez = (vez == 'X') ? 'O' : 'X';
            }
        }

        private boolean tabuleiroCheio() {
            for (char c : tabuleiro) {
                if (c == 0) return false;
            }
            return true;
        }

        private boolean checarVitoria(char jogador) {
            int[][] linhas = {
                    {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
                    {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                    {0, 4, 8}, {2, 4, 6}
            };
            for (int[] l : linhas) {
                if (tabuleiro[l[0]] == jogador && tabuleiro[l[1]] == jogador && tabuleiro[l[2]] == jogador) {
                    return true;
                }
            }
            return false;
        }
    }
}
