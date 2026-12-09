# Atividade 9.1 - TDD: calculadora e gerenciador de voos

## Proposta da atividade

Aplicar o ciclo Red-Green-Refactor a novas operações de calculadora e às regras de um gerenciador de voos.

## Resolução

### Calculadora

Para cada operação, primeiro definiria um exemplo que falha, depois implementaria o mínimo para fazê-lo passar e por fim refatoraria mantendo a suíte verde. A soma cobre inteiros, decimais, sinais, extremos e entradas inválidas conforme contrato; divisão cobre divisor zero; raiz quadrada cobre zero, positivos e negativos. Testes parametrizados podem compartilhar a estrutura de casos sem ocultar a expectativa.

| Entrada | Saída/resultado esperado |
|---|---|
| `2 + 3` | `5` |
| `-2 + 3` | `1` |
| `1.25 + 0.5` | `1.75` |
| `8 / 2` | `4` |
| `8 / 0` | exceção definida pelo contrato |
| `sqrt(0)` | `0` |
| `sqrt(9)` | `3` |
| `sqrt(-1)` | exceção definida pelo contrato |

### Gerenciador de voos

O modelo mínimo mantém voo, limite de assentos e passageiros. Regras testáveis: não adicionar o mesmo passageiro duas vezes ao mesmo voo; aceitar passageiros distintos enquanto houver assentos; rejeitar inclusão acima da lotação; liberar o assento após remoção, se a remoção fizer parte do contrato. Casos negativos devem provar que estado e contagem não mudam quando uma operação é rejeitada.

### Fluxo aplicado

Para evitar escrever a implementação antes dos exemplos, cada regra deve seguir: (1) teste que reproduz um comportamento ausente, (2) implementação mínima, (3) execução de todos os testes, (4) refatoração de nomes e duplicação sem alterar os resultados.

## Conclusão

TDD transforma regras em exemplos verificáveis e oferece retorno rápido durante mudanças. A qualidade depende de bons casos e de um contrato explícito para situações inválidas.

## Referências

- Kent Beck, *Test-Driven Development: By Example*.
- [JUnit 5 User Guide](https://docs.junit.org/5.13.4/user-guide/).
