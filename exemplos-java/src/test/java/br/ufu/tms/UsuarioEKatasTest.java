package br.ufu.tms;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestReporter;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioEKatasTest {

    private Usuario criarUsuario(Clock clock) {
        Usuario u = new Usuario(clock);
        u.setNome("Ana Silva");
        u.setEmail("ana.silva_1@example.com");
        u.setSenha("Segredo123!");
        return u;
    }

    @Test
    void testaValidacoesEAlgoritmosUsuario() {
        Clock clock = Clock.fixed(Instant.parse("2026-11-01T12:00:00Z"), ZoneOffset.UTC);
        Usuario u = criarUsuario(clock);

        assertTrue(u.autenticar("Segredo123!"));
        assertThrows(IllegalArgumentException.class, () -> u.setNome("Ana2"));
        assertThrows(IllegalArgumentException.class, () -> u.setEmail("ana@"));

        u.setSenha("abc", "MD5");
        assertTrue(u.autenticar("abc", "MD5"));
        assertThrows(IllegalArgumentException.class, () -> u.autenticar("abc", "NO-SUCH-HASH"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"errada", "", "Outra123!"})
    void testaSenhasIncorretas(String tentativa) {
        Usuario u = criarUsuario(Clock.fixed(Instant.EPOCH, ZoneOffset.UTC));
        assertFalse(u.autenticar(tentativa));
    }

    @Test
    void testaBloqueioNaQuartaTentativaELiberacaoAposUmMinuto() {
        AtomicReference<Instant> instante = new AtomicReference<>(Instant.parse("2026-11-01T12:00:00Z"));
        Clock relogioControlado = new Clock() {
            @Override public ZoneId getZone() { return ZoneOffset.UTC; }
            @Override public Clock withZone(ZoneId zone) { return this; }
            @Override public Instant instant() { return instante.get(); }
        };

        Usuario u = criarUsuario(relogioControlado);
        assertFalse(u.autenticar("errada"));
        assertFalse(u.autenticar("errada"));
        assertFalse(u.autenticar("errada"));
        assertThrows(ExceededAttemptsException.class, () -> u.autenticar("errada"));
        assertThrows(ExceededAttemptsException.class, () -> u.autenticar("Segredo123!"));

        instante.set(instante.get().plusSeconds(60));
        assertTrue(u.autenticar("Segredo123!"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"SHA-256", "SHA-1", "MD5"})
    void testaHashComValueSource(String algoritmo) {
        assertNotNull(Usuario.gerarHash("teste", algoritmo));
    }

    @ParameterizedTest
    @EnumSource(Usuario.AlgoritmoHash.class)
    void testaHashComEnumSource(Usuario.AlgoritmoHash algoritmo) {
        assertNotNull(Usuario.gerarHash("teste", algoritmo.getNome()));
    }

    @ParameterizedTest
    @EnumSource(Usuario.AlgoritmoHash.class)
    void testaLoginPorAlgoritmo(Usuario.AlgoritmoHash algoritmo) {
        Usuario u = criarUsuario(Clock.fixed(Instant.EPOCH, ZoneOffset.UTC));
        u.setSenha("teste", algoritmo.getNome());
        assertTrue(u.autenticar("teste", algoritmo.getNome()));
    }

    @ParameterizedTest
    @CsvSource({"SHA-256,true", "MD5,true", "SHA-1,true"})
    void testaAlgoritmosComCsvSource(String algoritmo, boolean valido) {
        assertEquals(valido, !Usuario.gerarHash("valor", algoritmo).isBlank());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/algoritmos.csv", numLinesToSkip = 1)
    void testaAlgoritmosComCsvFileSource(String algoritmo, boolean valido) {
        assertEquals(valido, !Usuario.gerarHash("valor", algoritmo).isBlank());
    }

    @RepeatedTest(2)
    void testaInjecaoDeContextoJUnit(TestInfo info, TestReporter reporter, RepetitionInfo repeticao) {
        reporter.publishEntry("teste", info.getDisplayName() + " repeticao " + repeticao.getCurrentRepetition());
        assertTrue(repeticao.getTotalRepetitions() >= 2);
    }

    @Test
    void testaKatasComHamcrest() {
        assertEquals("FizzBuzz", Katas.fizzBuzz(15));
        assertEquals("Fizz", Katas.fizzBuzz(9));
        assertEquals("Buzz", Katas.fizzBuzz(10));

        Katas.ConversorRomanos romanos = new Katas.ConversorRomanos();
        assertEquals("MCMXCIV", romanos.paraRomano(1994));
        assertEquals(40, romanos.paraArabico("XL"));
        assertThrows(IllegalArgumentException.class, () -> romanos.paraArabico("XLAC"));
        assertThat(romanos.paraRomano(4), is("IV"));

        assertEquals("A", Katas.vencedor(Katas.Jogada.PEDRA, Katas.Jogada.TESOURA));
        assertEquals("EMPATE", Katas.vencedor(Katas.Jogada.PAPEL, Katas.Jogada.PAPEL));
    }

    @Test
    void testaBerlinClockECheckout() {
        assertThat(Katas.relogioBerlim(13, 17, 0), containsString("RROO"));
        double total = Katas.checkout(List.of("A", "A", "A"), Map.of("A", 6.0), 3, "A", 15.0);
        assertEquals(15.0, total, 1e-9);
    }
}
