# Atividade 9.2 - Exercícios de TDD

## Proposta da atividade

Definir um escopo inicial e casos de teste para os katas dos slides, trabalhando em ciclos curtos.

## Resolução

### Validador de senhas

Critérios: pelo menos oito caracteres, uma letra maiúscula, uma minúscula, um dígito, um caractere especial e nenhum espaço. Começaria com uma senha válida; depois, retiraria um requisito de cada vez para assegurar que cada regra cause rejeição própria. Acrescentaria entradas nula/vazia conforme o contrato. A mensagem de erro pode indicar todas as regras não atendidas para orientar o usuário.

### Conversor arábico-romano

Separaria conversão nos dois sentidos. Testaria pares subtrativos `IV`, `IX`, `XL`, `XC`, `CD`, `CM`, além de sequências como `MMX`; validaria símbolos desconhecidos, repetição inválida e faixa aceita. Para conversão inversa, também verificaria a forma canônica reconvertendo o resultado.

### Conversor de unidades e moeda

Para unidades, testaria conversões inversas e casos de temperatura, cuja fórmula inclui deslocamento (não apenas multiplicação): `C = (F - 32) * 5/9`, `K = C + 273.15`. Valores precisam preservar precisão adequada e unidades incompatíveis devem ser rejeitadas. Para moedas, usaria códigos ISO como identificador e uma tabela de taxas injetada; não embutiria taxas de câmbio como constantes, pois mudam com o tempo. O teste usa taxas fixas controladas.

### Jogo da velha

Testaria tabuleiro inicial, alternância, vitória por linha/coluna/diagonal, empate, posição ocupada e coordenadas fora do tabuleiro. Após vitória ou empate, novos movimentos devem ser recusados. Um estado imutável ou uma cópia do tabuleiro facilita verificar que uma jogada inválida não alterou o jogo.

### Katas

Selecionaria FizzBuzz, algarismos romanos e jogo da velha para praticar TDD: cada requisito começa por um exemplo mínimo; depois entram limites e erros. Katas são exercícios de aprendizagem, então a solução deve priorizar ciclos e clareza antes de otimizações.

As funcionalidades dos cinco exercícios práticos do slide estão implementadas em [`exemplos-java`](../exemplos-java/README.md): taxas de moeda são injetadas (não fixadas como cotação atual); nomes de moeda usam códigos ISO; algarismos romanos aceitam apenas formas canônicas de 1 a 3999; as conversões de comprimento/peso são feitas via unidade-base e as de temperatura respeitam deslocamento; o jogo da velha alterna X/O, detecta vitória/empate e rejeita casas ocupadas ou fora do tabuleiro. A suíte testa casos válidos, limites e entradas inválidas.

## Conclusão

As regras com dependências externas (taxa de câmbio, relógio ou aleatoriedade) ficam previsíveis quando representadas por dependências injetadas. Os casos inválidos e de fronteira tornam o contrato explícito.

## Implementação e resultado

Os exercícios e os katas selecionados possuem implementação e testes JUnit no projeto [`exemplos-java`](../exemplos-java/README.md). Os 43 testes da suíte passaram, inclusive senha, conversores, jogo da velha, FizzBuzz, romanos e checkout.

## Referências

- [ISO 4217 - Currency codes](https://www.iso.org/iso-4217-currency-codes.html).
- [Kent Beck - Test-Driven Development: By Example](https://www.pearson.com/en-us/subject-catalog/p/test-driven-development-by-example/P200000000142/9780321146533).
