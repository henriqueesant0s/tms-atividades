# Atividade 6.1 - Testes automatizados com JUnit

## Proposta da atividade

Criar testes para uma saudação, ampliar uma calculadora e especificar testes para manipulação de strings e uma gerenciadora de tarefas.

## Resolução

### Saudação

```java
class HelloJUnit {
    String sayHello() { return "Hello, World of Tests!"; }
}

class HelloJUnitTest {
    @Test
    void retornaSaudacaoEsperada() {
        assertEquals("Hello, World of Tests!", new HelloJUnit().sayHello());
    }
}
```

### Casos para calculadora

| Operação | Caso válido | Caso limite/inválido esperado |
|---|---|---|
| Subtração | `7 - 2 = 5` | `2 - 7 = -5` |
| Multiplicação | `-3 * 4 = -12` | zero multiplicado por valor finito resulta em zero |
| Divisão | `9 / 3 = 3` | divisor zero deve seguir contrato explícito, por exemplo lançar `ArithmeticException` |
| Potência | `2^3 = 8` | expoente negativo e base zero conforme contrato |
| Raiz quadrada | `sqrt(9) = 3` | entrada negativa deve ser rejeitada ou produzir resultado definido pelo contrato |

Também testaria decimais, números negativos e extremos representáveis. Comparações de ponto flutuante devem usar tolerância quando apropriado.

### Strings e tarefas

Para strings, cobriria entrada vazia, nula (se permitida), caracteres acentuados/especiais, texto curto/longo, inversão, contagem sensível a maiúsculas e palíndromos. Para tarefas, verificaria adicionar/remover, duplicidade, conclusão individual e em lote, filtros por status, ordenação estável pela data e persistência em arquivo; leitura de arquivo ausente ou inválido também precisa de comportamento definido.

## Conclusão

Cada teste deve nomear o comportamento esperado e isolar uma regra. Casos inválidos e limites revelam defeitos que exemplos felizes não detectam.

## Implementação e resultado

As classes e testes estão em [`exemplos-java`](../exemplos-java/README.md). Foram executados casos de saudação, operações aritméticas e entradas inválidas, strings vazias/especiais/longas, tarefas duplicadas, conclusão, filtros, ordenação e persistência. A suíte JUnit passou: 43 testes, zero falhas e zero erros (inclui os demais exercícios das Aulas 07 a 09). O resultado detalhado é gerado pelo Maven Surefire em `target/surefire-reports/`.

## Referências

- [JUnit 5 User Guide](https://docs.junit.org/5.13.4/user-guide/).
