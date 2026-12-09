package br.ufu.tms;

import br.ufu.tms.Exercicios.*;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DublesTest {
    @Test void dummyFakeStubSpyAndMockHaveDistinctRoles() {
        // Dummy: parâmetro obrigatório, nunca consultado pelo cenário.
        Object dummy = new Object(); assertNotNull(dummy);
        // Fake: implementação pequena com estado real, mantida só em memória.
        Cartao fake = new CartaoBingo(Set.of(4, 9)); assertTrue(fake.marcar(4)); assertFalse(fake.vencedor());
        assertTrue(fake.marcar(9)); assertTrue(fake.vencedor());
        // Stub: resposta fixa de uma dependência para tornar o fluxo determinístico.
        Caller stub = () -> 4; assertEquals(4, stub.proximo());
        // Spy: delega ao objeto real e registra uma interação para inspeção posterior.
        class CallerSpy implements Caller { int chamadas; public int proximo(){chamadas++;return 9;} }
        CallerSpy spy = new CallerSpy(); assertEquals(9,spy.proximo()); assertEquals(1,spy.chamadas);
        // Mock: expectativa explícita de interação, útil para efeito externo.
        Anunciador mock = vencedores -> assertEquals(1,vencedores.size()); mock.anunciar(List.of(fake));
    }

    @Test void mockitoControlaCallerVerificaMarcacaoECapturaVencedores() {
        Caller caller=mock(Caller.class); when(caller.proximo()).thenReturn(7);
        Cartao cartao=mock(Cartao.class); when(cartao.vencedor()).thenReturn(true);
        Anunciador anunciador=mock(Anunciador.class);
        Bingo bingo=new Bingo(caller,List.of(cartao),anunciador);
        assertEquals(List.of(cartao),bingo.rodada());
        verify(cartao).marcar(7); verify(caller).proximo();
        ArgumentCaptor<List<Cartao>> captor=ArgumentCaptor.forClass(List.class);
        verify(anunciador).anunciar(captor.capture()); assertEquals(List.of(cartao),captor.getValue());
    }

    @Test void easymockRegistraExecucaoEInteracaoEsperada() {
        Caller caller=EasyMock.mock(Caller.class);
        EasyMock.expect(caller.proximo()).andReturn(12).once();
        EasyMock.replay(caller);
        assertEquals(12,caller.proximo());
        EasyMock.verify(caller);
    }

    @Test void easymockPodeSimularExcecaoDeDependencia() {
        Caller caller=EasyMock.mock(Caller.class);
        EasyMock.expect(caller.proximo()).andThrow(new IllegalStateException("sorteio indisponível"));
        EasyMock.replay(caller);
        assertEquals("sorteio indisponível",assertThrows(IllegalStateException.class,caller::proximo).getMessage());
        EasyMock.verify(caller);
    }

    @Test void easymockPermiteRespostaRepetidaStub() {
        Caller caller=EasyMock.mock(Caller.class);
        EasyMock.expect(caller.proximo()).andStubReturn(2);
        EasyMock.replay(caller);
        assertEquals(2,caller.proximo()); assertEquals(2,caller.proximo());
        EasyMock.verify(caller);
    }

    @Test void mockitoRetornaValorFixoDeUmStub() {
        Caller stub=mock(Caller.class); when(stub.proximo()).thenReturn(18);
        assertEquals(18,stub.proximo());
    }

    @Test void mockitoVerificaNumeroDeChamadas() {
        Caller mock=mock(Caller.class); when(mock.proximo()).thenReturn(5);
        mock.proximo(); mock.proximo(); verify(mock,times(2)).proximo();
    }
}
