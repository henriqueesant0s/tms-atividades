package br.ufu.tms;

import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DublesETddTest {

    @Test
    void testaTiposDeDubles() {
        Object dummy = new Object();
        assertNotNull(dummy);

        Bingo.Cartao fake = new Bingo.CartaoBingo(Set.of(4, 9));
        assertTrue(fake.marcar(4));
        assertFalse(fake.vencedor());
        assertTrue(fake.marcar(9));
        assertTrue(fake.vencedor());

        Bingo.Caller stub = () -> 4;
        assertEquals(4, stub.proximo());

        class CallerSpy implements Bingo.Caller {
            int chamadas = 0;
            @Override public int proximo() {
                chamadas++;
                return 9;
            }
        }
        CallerSpy spy = new CallerSpy();
        assertEquals(9, spy.proximo());
        assertEquals(1, spy.chamadas);

        Bingo.Anunciador mockManual = vencedores -> assertEquals(1, vencedores.size());
        mockManual.anunciar(List.of(fake));
    }

    @Test
    @SuppressWarnings("unchecked")
    void testaBingoIsoladoComMockito() {
        Bingo.Caller caller = mock(Bingo.Caller.class);
        when(caller.proximo()).thenReturn(7);

        Bingo.Cartao cartao = mock(Bingo.Cartao.class);
        when(cartao.vencedor()).thenReturn(true);

        Bingo.Anunciador anunciador = mock(Bingo.Anunciador.class);
        Bingo bingo = new Bingo(caller, List.of(cartao), anunciador);

        assertEquals(List.of(cartao), bingo.rodada());
        verify(cartao).marcar(7);
        verify(caller).proximo();

        ArgumentCaptor<List<Bingo.Cartao>> captor = ArgumentCaptor.forClass(List.class);
        verify(anunciador).anunciar(captor.capture());
        assertEquals(List.of(cartao), captor.getValue());
    }

    @Test
    void testaEasyMockRetornoUnico() {
        Bingo.Caller caller = EasyMock.mock(Bingo.Caller.class);
        EasyMock.expect(caller.proximo()).andReturn(12).once();
        EasyMock.replay(caller);

        assertEquals(12, caller.proximo());
        EasyMock.verify(caller);
    }

    @Test
    void testaEasyMockExcecao() {
        Bingo.Caller caller = EasyMock.mock(Bingo.Caller.class);
        EasyMock.expect(caller.proximo()).andThrow(new IllegalStateException("sorteio indisponível"));
        EasyMock.replay(caller);

        IllegalStateException ex = assertThrows(IllegalStateException.class, caller::proximo);
        assertEquals("sorteio indisponível", ex.getMessage());
        EasyMock.verify(caller);
    }

    @Test
    void testaEasyMockStubRepetido() {
        Bingo.Caller caller = EasyMock.mock(Bingo.Caller.class);
        EasyMock.expect(caller.proximo()).andStubReturn(2);
        EasyMock.replay(caller);

        assertEquals(2, caller.proximo());
        assertEquals(2, caller.proximo());
        EasyMock.verify(caller);
    }

    @Test
    void testaMockitoStubEContagem() {
        Bingo.Caller stub = mock(Bingo.Caller.class);
        when(stub.proximo()).thenReturn(18);
        assertEquals(18, stub.proximo());

        Bingo.Caller contador = mock(Bingo.Caller.class);
        when(contador.proximo()).thenReturn(5);
        contador.proximo();
        contador.proximo();
        verify(contador, times(2)).proximo();
    }

    interface ServicoCambio {
        double taxaParaUsd(String codigoMoeda);
    }

    @Test
    void testaConversorMoedaComMockDeCambio() {
        ServicoCambio cambio = mock(ServicoCambio.class);
        when(cambio.taxaParaUsd("USD")).thenReturn(1.0);
        when(cambio.taxaParaUsd("BRL")).thenReturn(0.2);

        TddExercicios.ConversorMoeda conversor = new TddExercicios.ConversorMoeda(Map.of(
                "USD", cambio.taxaParaUsd("USD"),
                "BRL", cambio.taxaParaUsd("BRL")
        ));

        assertEquals(50.0, conversor.converter(10.0, "USD", "BRL"), 1e-9);
        assertTrue(TddExercicios.ConversorMoeda.nomeMoeda("BRL").toLowerCase().contains("real"));
        verify(cambio).taxaParaUsd("USD");
        verify(cambio).taxaParaUsd("BRL");
    }

    @Test
    void testaConversorUnidades() {
        TddExercicios.ConversorUnidades conv = new TddExercicios.ConversorUnidades();
        assertEquals(1000.0, conv.converter(1, "km", "m", "comprimento"), 1e-9);
        assertEquals(1.0, conv.converter(1000, "g", "kg", "peso"), 1e-9);
        assertEquals(32.0, conv.converter(0, "C", "F", "temperatura"), 1e-9);
        assertThrows(IllegalArgumentException.class, () -> conv.converter(1, "km", "kg", "comprimento"));
    }

    @Test
    void testaValidadorSenha() {
        TddExercicios.ValidadorSenha validador = new TddExercicios.ValidadorSenha();
        assertTrue(validador.valida("Segura@123"));

        List<String> invalidas = List.of("Ab1@xyz", "abcdefghijkl", "ABCDEFGH1@", "Abcdefgh@", "Abcdef 1@");
        for (String senha : invalidas) {
            assertFalse(validador.valida(senha), senha);
        }
    }

    @Test
    void testaJogoDaVelha() {
        TddExercicios.JogoDaVelha jogo = new TddExercicios.JogoDaVelha();
        jogo.jogar(0, 0);
        assertThrows(IllegalArgumentException.class, () -> jogo.jogar(0, 0));
        jogo.jogar(1, 0);
        jogo.jogar(0, 1);
        jogo.jogar(1, 1);
        jogo.jogar(0, 2);
        assertEquals('X', jogo.getVencedor());
        assertThrows(IllegalArgumentException.class, () -> jogo.jogar(2, 2));

        TddExercicios.JogoDaVelha empatado = new TddExercicios.JogoDaVelha();
        int[][] jogadas = {{0, 0}, {0, 1}, {0, 2}, {1, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 0}, {2, 2}};
        for (int[] p : jogadas) {
            empatado.jogar(p[0], p[1]);
        }
        assertTrue(empatado.isEmpate());
    }

    @Test
    void testaVooUnicidadeELimite() {
        TddExercicios.Voo voo = new TddExercicios.Voo("TMS1", 2);
        voo.adicionar("Ana");
        assertThrows(IllegalArgumentException.class, () -> voo.adicionar("Ana"));
        voo.adicionar("Bia");
        assertThrows(IllegalStateException.class, () -> voo.adicionar("Caio"));
        assertEquals(2, voo.ocupacao());
    }
}
