# Atividade 7.2 - Code Katas

## Proposta da atividade

Resolver katas curtos para praticar ciclos pequenos de implementação, critérios explícitos e melhoria incremental.

## Resolução

### FizzBuzz

Para números de 1 a 100: múltiplos de 3 e 5 retornam `FizzBuzz`; apenas de 3, `Fizz`; apenas de 5, `Buzz`; os demais retornam a representação decimal. Os casos de teste incluem 1, 3, 5, 15 e valores imediatamente ao redor desses múltiplos. A ordem das condições importa: testar divisibilidade por 15 antes de 3 e 5 evita que o caso combinado seja absorvido pelos casos simples.

### Algarismos romanos

Uma abordagem para converter inteiro para romano usa símbolos em ordem decrescente com pares subtrativos: `M, CM, D, CD, C, XC, L, XL, X, IX, V, IV, I`. Para cada símbolo, emitir sua representação enquanto o valor restante for maior ou igual ao valor associado. Casos: `1 -> I`, `4 -> IV`, `9 -> IX`, `40 -> XL`, `1994 -> MCMXCIV`. Rejeitar zero, negativos e valores fora do intervalo escolhido (por exemplo 1 a 3999).

### Pedra, papel e tesoura

Modelaria cada jogada como enum e a regra em uma função pura: jogadas iguais empatam; os pares pedra/tesoura, tesoura/papel e papel/pedra vencem. Testes cobrem as três vitórias, três derrotas, três empates e entrada inválida.

Os demais katas dos slides (Bingo, Relógio de Berlim e Back to the Checkout) também se beneficiam de decomposição em funções pequenas e testes de exemplos, limites e estado. Para o caixa, os testes devem verificar preço individual, quantidade promocional e mistura de produtos, sem codificar regras promocionais dentro da apresentação do resultado.

As implementações de FizzBuzz, algarismos romanos, Pedra/Papel/Tesoura, relógio de Berlim e checkout estão na suíte [`exemplos-java`](../exemplos-java/README.md). O sexto kata, Bingo, é implementado separando cartão, sorteador e coordenador e está coberto na atividade seguinte. O relatório JUnit da execução registrou os casos aprovados.

## Conclusão

Katas facilitam repetir o ciclo de hipótese, exemplo, implementação mínima e refatoração. Casos pequenos e explícitos ajudam a perceber quando uma mudança quebra uma regra anterior.

## Referências

- [Agile Katas](https://agilekatas.co.uk/).
- [CodeKata - Back to the Checkout](http://codekata.com/kata/kata09-back-to-the-checkout/).
