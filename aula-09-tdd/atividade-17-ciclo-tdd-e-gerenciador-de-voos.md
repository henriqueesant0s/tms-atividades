# Atividade 9.1 - Ciclo TDD na calculadora e no gerenciador de voos

## 1. Revisitando a calculadora em ciclos TDD

Para soma, divisão e raiz quadrada (`Calculadora.java` e `CalculadoraEStringsTest.java`), segui o ciclo curto de TDD (primeiro escrever o teste falhando no Red, implementar o mínimo para ficar verde no Green e depois organizar no Refactor):
- Soma: casos positivos, negativos e decimais (`2 + 3`, `-2 + 3`, `1.25 + 0.5`) agrupados com `@ParameterizedTest` e `@CsvSource`.
- Divisão: divisão normal (`9 / 3 = 3`, `5.0 / 2.0 = 2.5`) e divisor zero lançando `ArithmeticException`.
- Raiz quadrada: `sqrt(0)`, `sqrt(9)` e número negativo lançando `IllegalArgumentException`.

## 2. Gerenciador de voos (`Voo.java`)

Implementei a classe `Voo` (em `TddExercicios.java`) aplicando TDD para incluir as duas regras pedidas na atividade:
1. Não permitir o mesmo passageiro duas vezes no mesmo voo: escrevi o teste tentando adicionar `"Ana"` duas vezes esperando `IllegalArgumentException`, implementei a checagem usando `Set<String>` e depois limpei a validação de nome nulo/vazio junto.
2. Limite máximo de passageiros por voo: escrevi o teste criando um voo com capacidade `2`, inserindo `"Ana"` e `"Bia"` e tentando adicionar `"Caio"` esperando `IllegalStateException` (confirmando que `ocupacao()` continua `2`), e implementei a verificação `passageiros.size() >= limite`.

## Links consultados
- Kent Beck (Canon TDD): https://tidyfirst.substack.com/p/canon-tdd
- Martin Fowler (TDD): https://martinfowler.com/bliki/TestDrivenDevelopment.html
