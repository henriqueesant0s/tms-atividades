# Atividade 6.1 - Primeiros testes com JUnit 5

Anotações e resumo dos exercícios práticos da Aula 6 feitos em Java com JUnit 5 no projeto `exemplos-java`.

## 1. HelloJUnit
Criei `HelloJUnit.java` com o método `sayHello()` retornando `"Hello, World of Tests!"` e um teste simples usando `assertEquals` para conferir o texto exato.

## 2. Calculadora (Partes 1 e 2)
Estendi a calculadora com soma, subtração, multiplicação, divisão, potência e raiz quadrada (`Calculadora.java`). Nos testes cobri:
- inteiros, decimais e números negativos (usando margem de tolerância em `double`);
- limites como `sqrt(0)` e multiplicação com `Double.MAX_VALUE`;
- erros esperados com `assertThrows`: divisão por zero (`ArithmeticException`) e raiz de número negativo (`IllegalArgumentException`);
- anotações vistas na aula para organizar melhor a suíte: `@DisplayName`, `@Nested`, `@Tag` e `Assumptions.assumeTrue`.

## 3. Manipulação de strings
Em `ManipuladorStrings.java` coloquei os métodos `inverter`, `contar`, `palindromo` (ignorando espaços, pontuação e caixa), `maiusculas` e `minusculas`. Nos testes validei string vazia, `null` (lançando `NullPointerException`), caracteres acentuados e especiais (`"Açã!"`), palíndromo com frase e uma string longa de 10.000 caracteres.

## 4. Lista de tarefas
Em `Tarefa.java` e `GerenciadorTarefas.java` implementei adicionar, remover, marcar uma ou todas as tarefas como concluídas, filtrar por status, ordenar por data de criação e salvar/carregar em arquivo texto. Nos testes chequei bloqueio de tarefa duplicada (mesmo ID), ordenação correta mesmo inserindo fora de ordem e leitura do arquivo temporário gerado.

## Código e execução
Os arquivos Java e os testes dessa aula estão em [`exemplos-java`](../exemplos-java/README.md) (`CalculadoraEStringsTest.java`), rodando com `mvn test`.

## Referência
- JUnit 5 User Guide: https://junit.org/junit5/docs/current/user-guide/
