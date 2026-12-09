# Atividade 8.2 - Kata de Bingo com dublês

## Proposta da atividade

Separar o jogo de Bingo em componentes e testar cada responsabilidade isoladamente com interfaces e dublês.

## Resolução

### Componentes

- `Card`: mantém números e marcações, rejeita marcação inválida e informa se completou a condição de vitória definida.
- `Caller`: sorteia números sem repetição e expõe o histórico de chamadas.
- `Bingo`: coordena participantes, chama o próximo número e consulta cartões para detectar vencedores.

### Contratos de teste

1. `Card`: número existente é marcado; número ausente não altera o cartão; marcações repetidas não mudam o resultado; cartão completo vence.
2. `Caller`: retorna número permitido, não repete números e encerra ou sinaliza quando o conjunto se esgota.
3. `Bingo`: solicita uma chamada, repassa o número aos cartões e anuncia exatamente os vencedores; sem cartão vencedor, continua o jogo.

Para testar `Bingo`, substituiria `Caller` por stub/mock de chamadas determinísticas e cartões por fakes com estado controlado. Assim, a lógica de coordenação é testada sem aleatoriedade. Testes próprios para `Caller` verificariam a distribuição e ausência de repetição sem depender de uma sequência específica.

## Conclusão

Interfaces deixam explícitas as fronteiras entre componentes. Dublês controlam dependências não determinísticas e ajudam a verificar cada parte sem executar o jogo inteiro.

## Implementação e resultado

`Bingo`, `CartaoBingo` e as interfaces `Caller`, `Cartao` e `Anunciador` estão em [`exemplos-java`](../exemplos-java/README.md). O teste Mockito fixa a chamada do sorteador, confere que o número foi marcado no cartão e captura a lista anunciada; um teste separado usa cartão real com números determinísticos. Esses testes passaram junto com a suíte JUnit.

## Referências

- [Mockito documentation](https://site.mockito.org/).
- [JUnit 5 User Guide](https://docs.junit.org/5.13.4/user-guide/).
