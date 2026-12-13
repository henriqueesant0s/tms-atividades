# Exemplos Java - TMS

Projeto Maven (Java 17+) com as classes e testes unitários de estudo das Aulas 06 a 09.

## Organização das classes

- `HelloJUnit.java` e `Calculadora.java` - primeiros testes, operações e exceções (Aula 06 e 09)
- `ManipuladorStrings.java`, `Tarefa.java` e `GerenciadorTarefas.java` - strings e lista de tarefas com arquivo (Aula 06)
- `Usuario.java` e `ExceededAttemptsException.java` - validação, hash e bloqueio de tentativas (Aula 07)
- `Katas.java` - FizzBuzz, Pedra/Papel/Tesoura, Romanos, Relógio de Berlim e Checkout (Aula 07)
- `Bingo.java` - interfaces `Caller`, `Cartao`, `Anunciador` e `CartaoBingo` (Aula 08)
- `TddExercicios.java` - `Voo`, `ValidadorSenha`, `ConversorMoeda`, `ConversorUnidades` e `JogoDaVelha` (Aula 09)

## Como rodar os testes

Dentro da pasta `exemplos-java`:

```bash
mvn test
```

Os relatórios ficam em `target/surefire-reports/`.
