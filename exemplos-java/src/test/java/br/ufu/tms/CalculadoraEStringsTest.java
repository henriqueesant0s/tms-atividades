package br.ufu.tms;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraEStringsTest {
    private final Calculadora calc = new Calculadora();

    @Test
    void testaHelloJUnit() {
        HelloJUnit hello = new HelloJUnit();
        assertEquals("Hello, World of Tests!", hello.sayHello());
    }

    @ParameterizedTest
    @CsvSource({"2,3,5", "-2,3,1", "1.25,0.5,1.75"})
    void testaSomaParametrizada(double a, double b, double esperado) {
        assertEquals(esperado, calc.somar(a, b), 1e-9);
    }

    @Test
    void testaOperacoesBasicasEPotencia() {
        assertAll(
                () -> assertEquals(5, calc.subtrair(7, 2)),
                () -> assertEquals(-12, calc.multiplicar(-3, 4)),
                () -> assertEquals(3, calc.dividir(9, 3)),
                () -> assertEquals(8, calc.potencia(2, 3)),
                () -> assertEquals(3, calc.raiz(9))
        );
    }

    @Test
    void testaLimitesEExcecoesCalculadora() {
        assertEquals(0, calc.raiz(0));
        assertEquals(0, calc.multiplicar(0, Double.MAX_VALUE));
        assertThrows(ArithmeticException.class, () -> calc.dividir(1, 0));
        assertThrows(IllegalArgumentException.class, () -> calc.raiz(-1));
    }

    @Nested
    @DisplayName("Casos extras da Calculadora")
    @Tag("calculadora")
    class CalculadoraExtrasTest {
        @Test
        @DisplayName("Potencia com base negativa e expoente par")
        void potenciaBaseNegativa() {
            Assumptions.assumeTrue(Double.isFinite(calc.potencia(-2, 4)));
            assertEquals(16.0, calc.potencia(-2, 4), 1e-9);
        }

        @Test
        @DisplayName("Divisao de decimais")
        void divisaoDecimal() {
            assertEquals(2.5, calc.dividir(5.0, 2.0), 1e-9);
        }
    }

    @Test
    void testaManipuladorStrings() {
        ManipuladorStrings ms = new ManipuladorStrings();
        assertEquals("", ms.inverter(""));
        assertEquals("!ãçA", ms.inverter("Açã!"));
        assertEquals(3, ms.contar("banana", 'a'));
        assertTrue(ms.palindromo("A man, a plan, a canal: Panama"));
        assertEquals("ABC", ms.maiusculas("abc"));
        assertEquals("abc", ms.minusculas("ABC"));
        assertThrows(NullPointerException.class, () -> ms.inverter(null));

        String longa = "a".repeat(10000);
        assertEquals(longa, ms.inverter(longa));
    }

    @Test
    void testaGerenciadorTarefasEPersistencia() throws Exception {
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        Tarefa t1 = new Tarefa("1", "ler", Instant.parse("2026-09-03T10:00:00Z"), false);
        Tarefa t2 = new Tarefa("2", "estudar", Instant.parse("2026-09-04T10:00:00Z"), false);

        gerenciador.adicionar(t2);
        gerenciador.adicionar(t1);
        assertThrows(IllegalArgumentException.class, () -> gerenciador.adicionar(t1));

        gerenciador.concluir("1");
        assertEquals(List.of("1"), gerenciador.porStatus(true).stream().map(Tarefa::getId).toList());
        assertEquals(List.of("1", "2"), gerenciador.ordenadasPorCriacao().stream().map(Tarefa::getId).toList());

        gerenciador.concluirTodas();
        assertEquals(2, gerenciador.porStatus(true).size());

        Path arquivo = Files.createTempFile("tarefas", ".txt");
        gerenciador.salvar(arquivo);
        assertEquals(gerenciador.todas(), GerenciadorTarefas.carregar(arquivo).todas());
        Files.deleteIfExists(arquivo);
    }
}
