# Exemplos práticos - Testes e Manutenção de Software

Projeto Java 17 com as implementações e testes das atividades práticas das Aulas 06 a 09. Os exercícios estão agrupados como classes internas de `br.ufu.tms.Exercicios`, para manter o exemplo compacto e fácil de executar.

## Cobertura

| Conteúdo dos slides | Implementação/testes |
|---|---|
| Aula 06 - JUnit | `HelloJUnit`, `Calculadora`, `ManipuladorStrings`, `GerenciadorTarefas` e persistência em arquivo |
| Aula 07 - JUnit avançado | `Usuario`, `Hasher`, algoritmo intercambiável, validação de campos, limite de tentativas, testes parametrizados, `TestInfo`, `TestReporter` e `RepetitionInfo` |
| Aula 07 - Katas | FizzBuzz, algarismos romanos, Pedra/Papel/Tesoura, relógio de Berlim, checkout; Bingo na Aula 08 |
| Aula 08 - Dublês | Dummy, fake, stub, spy, Mockito, EasyMock e coordenação do Bingo com `Caller`, `Cartao` e `Anunciador` |
| Aula 09 - TDD | Calculadora, senha, moedas, algarismos romanos, conversão de unidades, jogo da velha e gerenciador de voos |

## Executar

Com JDK 17 ou superior e Maven:

```bash
mvn test
```

Os relatórios XML e texto do Surefire aparecem em `target/surefire-reports/`. A suíte usa dependências declaradas no `pom.xml`.

As APIs de hash e conversão servem para exercícios. O hash demonstrativo não tem salt nem custo adaptativo e não deve ser usado para armazenar senhas em aplicações reais. As taxas de câmbio são fornecidas pelo chamador, pois mudam e não são consultadas em serviço externo.
