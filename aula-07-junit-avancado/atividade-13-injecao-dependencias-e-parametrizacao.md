# Atividade 7.1 - Injeção de dependências, testes parametrizados e Hamcrest

## 1. Classe `Usuario` e controle de tentativas

Completei a classe `Usuario.java` com validação de nome (sem números nem caracteres especiais, apenas letras e espaços), validação de e-mail no formato `usuario@dominio` e hash de senha com `MessageDigest` + `Base64`.

Para conseguir testar a regra de tempo sem travar o teste esperando 1 minuto de verdade, passei um `Clock` por construtor. Assim deu para testar direto que:
- até 3 senhas erradas em menos de 30 segundos só retornam `false`;
- na 4ª tentativa errada dentro dos 30 segundos, lança `ExceededAttemptsException` e bloqueia a conta por 60 segundos;
- avançando o relógio de teste em 60 segundos, o login volta a funcionar.

Também usei `@RepeatedTest` com `TestInfo`, `TestReporter` e `RepetitionInfo` em `UsuarioEKatasTest.java` para acompanhar no console cada repetição executada.

## 2. Testes parametrizados e comparação das fontes

Adicionei a sobrecarga de autenticação aceitando o algoritmo (`SHA-256`, `SHA-1`, `MD5`) e lançando `IllegalArgumentException` quando entra um algoritmo inválido (como `"NO-SUCH-HASH"`).

Testei as quatro anotações vistas em aula e achei o seguinte na prática:
- `@ValueSource`: mais simples quando só preciso passar uma lista pequena de valores únicos (como senhas erradas ou nomes de algoritmos).
- `@EnumSource`: evita erro de digitação quando os valores já estão em um enum (`AlgoritmoHash`), mas não serve para mandar texto inválido fora do enum.
- `@CsvSource`: prático para colocar entrada e resultado esperado juntos na mesma linha (`"SHA-256,true"`), bom para tabelas pequenas.
- `@CsvFileSource`: melhor quando tem bastante linha de teste, porque tira os dados de dentro da classe Java e joga para `src/test/resources/algoritmos.csv`.

## 3. Reescrita com Hamcrest

Depois de olhar os tutoriais do Hamcrest, testei reescrever algumas asserções usando `assertThat`, `is(...)` e `containsString(...)` (por exemplo, checando a saída do conversor romano e do relógio de Berlim). Para conferir pedaços de string e coleções achei mais fácil de ler do que vários `assertTrue`, mas para comparações simples de igualdade o `assertEquals` normal do JUnit continua bem direto.

## Código
Implementado em [`exemplos-java`](../exemplos-java/README.md) (`Usuario.java`, `UsuarioEKatasTest.java` e `algoritmos.csv`).

## Links consultados
- JUnit 5 Parameterized Tests: https://junit.org/junit5/docs/current/user-guide/#writing-tests-parameterized-tests
- Hamcrest Tutorial: https://hamcrest.org/JavaHamcrest/tutorial
- Vogella Hamcrest: https://www.vogella.com/tutorials/Hamcrest/article.html
