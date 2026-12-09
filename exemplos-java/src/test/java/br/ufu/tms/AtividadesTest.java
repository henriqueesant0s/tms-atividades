package br.ufu.tms;

import br.ufu.tms.Exercicios.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestReporter;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.nio.file.Files;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

class AtividadesTest {
    private final Calculadora calc = new Calculadora();

    @Test void helloWorld() { assertEquals("Hello, World of Tests!", new HelloJUnit().sayHello()); }
    @ParameterizedTest @CsvSource({"2,3,5", "-2,3,1", "1.25,0.5,1.75"})
    void somaParametrizada(double a, double b, double esperado) { assertEquals(esperado, calc.somar(a,b), 1e-9); }
    @Test void demaisOperacoes() {
        assertAll(() -> assertEquals(5, calc.subtrair(7,2)), () -> assertEquals(-12,calc.multiplicar(-3,4)),
                () -> assertEquals(3,calc.dividir(9,3)), () -> assertEquals(8,calc.potencia(2,3)), () -> assertEquals(3,calc.raiz(9)));
    }
    @Test void limitesEEntradasInvalidasDaCalculadora() {
        assertEquals(0,calc.raiz(0)); assertEquals(0,calc.multiplicar(0,Double.MAX_VALUE));
        assertThrows(ArithmeticException.class,() -> calc.dividir(1,0));
        assertThrows(IllegalArgumentException.class,() -> calc.raiz(-1));
    }
    @Test void stringsVaziasEspeciaisELongas() {
        ManipuladorStrings s=new ManipuladorStrings();
        assertEquals("",s.inverter("")); assertEquals("!ãçA",s.inverter("Açã!"));
        assertEquals(3,s.contar("banana",'a')); assertTrue(s.palindromo("A man, a plan, a canal: Panama"));
        assertEquals("ABC",s.maiusculas("abc")); assertEquals("abc",s.minusculas("ABC"));
        assertThrows(NullPointerException.class,() -> s.inverter(null));
        String longa="a".repeat(10000); assertEquals(longa,s.inverter(longa));
    }
    @Test void tarefasFiltramOrdenamConcluemEPersistem() throws Exception {
        GerenciadorTarefas g=new GerenciadorTarefas();
        Tarefa t1=new Tarefa("1","ler",Instant.parse("2026-09-03T10:00:00Z"),false);
        Tarefa t2=new Tarefa("2","estudar",Instant.parse("2026-09-04T10:00:00Z"),false);
        g.adicionar(t2); g.adicionar(t1); assertThrows(IllegalArgumentException.class,() -> g.adicionar(t1));
        g.concluir("1"); assertEquals(List.of("1"),g.porStatus(true).stream().map(Tarefa::id).toList());
        assertEquals(List.of("1","2"),g.ordenadasPorCriacao().stream().map(Tarefa::id).toList());
        g.concluirTodas(); assertEquals(2,g.porStatus(true).size());
        var file=Files.createTempFile("tarefas",".txt"); g.salvar(file);
        assertEquals(g.todas(),GerenciadorTarefas.carregar(file).todas()); Files.deleteIfExists(file);
    }

    private Usuario usuarioComRelogio(Clock clock) {
        Usuario u=new Usuario(new ShaHasher(),clock); u.setNome("Ana Silva"); u.setEmail("ana.silva_1@example.com"); u.setSenha("Segredo123!"); return u;
    }
    @Test void usuarioValidaCamposEAutenticaComAlgoritmos() {
        Clock clock=Clock.fixed(Instant.parse("2026-11-01T12:00:00Z"),ZoneOffset.UTC);
        Usuario u=usuarioComRelogio(clock); assertTrue(u.autenticar("Segredo123!"));
        assertThrows(IllegalArgumentException.class,() -> u.setNome("Ana2"));
        assertThrows(IllegalArgumentException.class,() -> u.setEmail("ana@"));
        u.setSenha("abc", "MD5"); assertTrue(u.autenticarComAlgoritmo("abc","MD5"));
        assertThrows(IllegalArgumentException.class,() -> u.autenticar("abc","NO-SUCH-HASH"));
    }
    @ParameterizedTest @ValueSource(strings={"errada", "", "Outra123!"})
    void valoresDeAutenticacaoDiferentesFalham(String entrada) {
        Usuario u=usuarioComRelogio(Clock.fixed(Instant.EPOCH,ZoneOffset.UTC));
        assertFalse(u.autenticar(entrada));
    }
    @Test void bloqueiaQuartaTentativaELiberaDepoisDeUmMinuto() {
        var clock=new java.util.concurrent.atomic.AtomicReference<>(Instant.parse("2026-11-01T12:00:00Z"));
        Usuario u=usuarioComRelogio(Clock.fixed(clock.get(),ZoneOffset.UTC));
        // Relógio injetável para a borda temporal da política.
        Clock mutable=new Clock(){ public ZoneOffset getZone(){return ZoneOffset.UTC;} public Clock withZone(java.time.ZoneId z){return this;} public Instant instant(){return clock.get();} };
        Usuario usuario=usuarioComRelogio(mutable);
        assertFalse(usuario.autenticar("errada")); assertFalse(usuario.autenticar("errada")); assertFalse(usuario.autenticar("errada"));
        assertThrows(ExceededAttemptsException.class,() -> usuario.autenticar("errada"));
        assertThrows(ExceededAttemptsException.class,() -> usuario.autenticar("Segredo123!"));
        clock.set(clock.get().plusSeconds(60)); assertTrue(usuario.autenticar("Segredo123!"));
    }
    @ParameterizedTest @ValueSource(strings={"SHA-256","SHA-1","MD5"})
    void hasheaComAlgoritmosConhecidos(String algoritmo) { assertNotNull(new ShaHasher().hash("x",algoritmo)); }
    @ParameterizedTest @EnumSource(AlgoritmoHash.class)
    void enumeraAlgoritmos(AlgoritmoHash algoritmo) { assertNotNull(new ShaHasher().hash("x",algoritmo.nome())); }
    @ParameterizedTest @EnumSource(AlgoritmoHash.class)
    void usuarioArmazenaSenhaNoAlgoritmoSelecionado(AlgoritmoHash algoritmo) {
        Usuario u=usuarioComRelogio(Clock.fixed(Instant.EPOCH,ZoneOffset.UTC));
        u.setSenha("teste",algoritmo.nome()); assertTrue(u.autenticar("teste",algoritmo.nome()));
    }
    @ParameterizedTest @CsvFileSource(resources="/algoritmos.csv",numLinesToSkip=1)
    void leDadosDeArquivo(String algoritmo, boolean valido) { assertEquals(valido, !new ShaHasher().hash("x",algoritmo).isBlank()); }
    @ParameterizedTest @CsvSource({"SHA-256,true", "MD5,true", "SHA-1,true"})
    void csvDocumentaAlgoritmoEResultado(String algoritmo, boolean esperado) { assertEquals(esperado,!new ShaHasher().hash("valor",algoritmo).isBlank()); }
    @RepeatedTest(2) void injetaContextoJUnit(TestInfo info, TestReporter reporter, RepetitionInfo repeticao) {
        reporter.publishEntry("teste",info.getDisplayName()+" repetição "+repeticao.getCurrentRepetition());
        assertTrue(repeticao.getTotalRepetitions() >= 2);
    }

    @Test void katasFizzBuzzRomanosEJogadas() {
        assertEquals("FizzBuzz",Exercicios.fizzBuzz(15)); assertEquals("Fizz",Exercicios.fizzBuzz(9)); assertEquals("Buzz",Exercicios.fizzBuzz(10));
        ConversorRomanos r=new ConversorRomanos(); assertEquals("MCMXCIV",r.paraRomano(1994)); assertEquals(40,r.paraArabico("XL"));
        assertThrows(IllegalArgumentException.class,() -> r.paraArabico("XLAC"));
        assertEquals("A",Exercicios.vencedor(Jogada.PEDRA,Jogada.TESOURA)); assertEquals("EMPATE",Exercicios.vencedor(Jogada.PAPEL,Jogada.PAPEL));
        assertThat(r.paraRomano(4),is("IV"));
    }
    @Test void berlinClockCheckoutEConversaoDeMoeda() {
        assertThat(Exercicios.relogioBerlim(13,17,0),containsString("RROO"));
        assertEquals(15.0,Exercicios.checkout(List.of("A","A","A"),Map.of("A",6.0),3,"A",15.0),1e-9);
        ConversorMoeda c=new ConversorMoeda(Map.of("USD",1d,"EUR",1.1,"BRL",.2));
        assertEquals(2,c.converter(10,"BRL","USD"),1e-9); assertTrue(ConversorMoeda.nomeMoeda("BRL").toLowerCase().contains("real"));
    }
    @Test void conversorUnidadesTodasAsCategorias() {
        ConversorUnidades c=new ConversorUnidades();
        assertEquals(1000,c.converter(1,"km","m","comprimento"),1e-9);
        assertEquals(1,c.converter(1000,"g","kg","peso"),1e-9);
        assertEquals(32,c.converter(0,"C","F","temperatura"),1e-9);
        assertThrows(IllegalArgumentException.class,() -> c.converter(1,"km","kg","comprimento"));
    }
    @Test void senhaComRegrasIndividuais() {
        ValidadorSenha v=new ValidadorSenha(); assertTrue(v.valida("Segura@123"));
        for(String invalida:List.of("Ab1@xyz","abcdefghijkl","ABCDEFGH1@","Abcdefgh@","Abcdef 1@")) assertFalse(v.valida(invalida),invalida);
    }
    @Test void jogoDaVelhaGanhaEmpataERejeitaJogada() {
        JogoDaVelha j=new JogoDaVelha(); j.jogar(0,0); assertThrows(IllegalArgumentException.class,() -> j.jogar(0,0));
        j.jogar(1,0); j.jogar(0,1); j.jogar(1,1); j.jogar(0,2); assertEquals('X',j.vencedor());
        assertThrows(IllegalArgumentException.class,() -> j.jogar(2,2));
        JogoDaVelha empate=new JogoDaVelha(); int[][] jogadas={{0,0},{0,1},{0,2},{1,1},{1,0},{1,2},{2,1},{2,0},{2,2}};
        for(int[] p:jogadas) empate.jogar(p[0],p[1]); assertTrue(empate.empate());
    }
    @Test void vooImpedeDuplicidadeELotacao() {
        Voo v=new Voo("TMS1",2); v.adicionar("Ana"); assertThrows(IllegalArgumentException.class,() -> v.adicionar("Ana"));
        v.adicionar("Bia"); assertThrows(IllegalStateException.class,() -> v.adicionar("Caio")); assertEquals(2,v.ocupacao());
    }
}
