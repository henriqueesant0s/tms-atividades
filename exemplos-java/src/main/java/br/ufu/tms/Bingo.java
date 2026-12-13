package br.ufu.tms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Bingo {

    public interface Caller {
        int proximo();
    }

    public interface Cartao {
        boolean marcar(int numero);
        boolean vencedor();
    }

    public interface Anunciador {
        void anunciar(List<Cartao> vencedores);
    }

    public static class CartaoBingo implements Cartao {
        private final Set<Integer> numeros;
        private final Set<Integer> marcados = new HashSet<>();

        public CartaoBingo(Set<Integer> numeros) {
            this.numeros = new HashSet<>(numeros);
        }

        @Override
        public boolean marcar(int numero) {
            if (!numeros.contains(numero)) {
                return false;
            }
            marcados.add(numero);
            return true;
        }

        @Override
        public boolean vencedor() {
            return marcados.containsAll(numeros);
        }
    }

    private final Caller caller;
    private final List<Cartao> cartoes;
    private final Anunciador anunciador;

    public Bingo(Caller caller, List<Cartao> cartoes, Anunciador anunciador) {
        this.caller = caller;
        this.cartoes = new ArrayList<>(cartoes);
        this.anunciador = anunciador;
    }

    public List<Cartao> rodada() {
        int sorteado = caller.proximo();
        List<Cartao> vencedores = new ArrayList<>();
        for (Cartao cartao : cartoes) {
            cartao.marcar(sorteado);
            if (cartao.vencedor()) {
                vencedores.add(cartao);
            }
        }
        if (!vencedores.isEmpty()) {
            anunciador.anunciar(vencedores);
        }
        return vencedores;
    }
}
