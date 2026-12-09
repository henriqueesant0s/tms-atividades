# Atividade 7.1 - Dependências e testes parametrizados

## Proposta da atividade

Testar uma classe de usuário com dependências substituíveis, validar entradas e bloqueio temporário de autenticação e comparar fontes de dados de testes parametrizados.

## Resolução

### Separação das responsabilidades

O cálculo do hash e a medição do tempo não devem depender diretamente do relógio do sistema nem ser recriados dentro do método de autenticação. Injetaria `PasswordHasher` e `Clock` por construtor; nos testes, um hasher falso previsível e um relógio controlável permitem testar os limites temporais sem esperar de verdade.

```java
interface PasswordHasher { String hash(String senha); }

final class Usuario {
    private final PasswordHasher hasher;
    private String nome;
    private String email;
    private String senhaHash;

    Usuario(PasswordHasher hasher) { this.hasher = hasher; }
    void setSenha(String senha) {
        if (senha == null || senha.isBlank()) throw new IllegalArgumentException("Senha obrigatória");
        senhaHash = hasher.hash(senha);
    }
}
```

As validações cobririam nome somente com letras e espaços; e-mail com uma parte local não vazia e domínio; campos nulos/vazios; e autenticação. Para limitar tentativas: até três falhas na janela de 30 segundos; na quarta, lançar `ExceededAttemptsException` e bloquear por um minuto. Testaria instantes imediatamente antes, no limite e depois do bloqueio, além de autenticação bem-sucedida e reinício da contagem segundo a regra definida.

### Parametrização

`@ValueSource` serve para muitos valores simples; `@EnumSource` percorre enumerações; `@CsvSource` deixa entrada e resultado lado a lado; `@CsvFileSource` é útil quando os dados tabulares crescem. Um teste parametrizado mantém uma única regra e varia os dados, mas muitos campos ou resultados obscuros reduzem a legibilidade. Hamcrest pode tornar relações compostas mais descritivas; deve ser usado quando melhora a leitura, não apenas para substituir toda asserção.

No projeto, `@ValueSource` envia senhas incorretas; `@EnumSource` percorre `SHA_256`, `SHA_1` e `MD5`; `@CsvSource` e `@CsvFileSource` exercitam os algoritmos em dados em linha e em CSV externo. Exemplo Hamcrest executado: `assertThat(roman.paraRomano(4), is("IV"))`. O teste de limite usa um `Clock` controlável: três falhas são permitidas, a quarta lança `ExceededAttemptsException`, o usuário fica bloqueado por 60 segundos e, ao expirar o período, pode tentar novamente. As classes de teste também registram o nome e o número da repetição usando `TestInfo`, `TestReporter` e `RepetitionInfo`.

## Conclusão

Injetar dependências torna tempo, hash e regras observáveis sob teste. A escolha da fonte parametrizada depende da complexidade e da manutenção dos dados de cada cenário.

## Implementação e resultado

O exercício Java e sua suíte executável estão em [`exemplos-java`](../exemplos-java/README.md). As três fontes de argumentos e o teste de exceção para algoritmo desconhecido foram executados na suíte de 43 testes, sem falhas.

## Referências

- [JUnit 5 User Guide - Parameterized Tests](https://docs.junit.org/5.13.4/user-guide/#writing-tests-parameterized-tests).
- [Hamcrest Tutorial](https://hamcrest.org/JavaHamcrest/tutorial).
