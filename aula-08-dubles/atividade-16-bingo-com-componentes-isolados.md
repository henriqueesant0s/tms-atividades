# Atividade 8.2 - Everyday Mockito e Bingo com componentes isolados

## 1. Estudo do guia Everyday Mockito

Li os exemplos do artigo *A Unit Testing Practitioner's Guide to Everyday Mockito* (Toptal) e do repositório `mockito-demo` para ver o uso do Mockito no dia a dia. Os recursos principais que repliquei nos testes de `DublesETddTest.java` foram criação de mocks com `mock(...)`, definição de retornos com `when/thenReturn`, conferência de chamadas com `verify`/`times` e captura de argumentos com `ArgumentCaptor`.

## 2. Bingo separado em componentes (`Cartao`, `Caller` e `Bingo`)

Separei o jogo em interfaces em `Bingo.java` para que cada parte possa ser testada sem depender das outras prontas:
- `Cartao` (`CartaoBingo`): guarda os números da cartela, marca um número sorteado (`marcar`) e diz se completou (`vencedor`).
- `Caller`: devolve o próximo número sorteado (`proximo`).
- `Bingo` (junto com `Anunciador`): pede o número ao `Caller`, marca em todos os cartões e chama `anunciar` se houver vencedor.

Nos testes (`DublesETddTest.java`):
- `CartaoBingo` foi testado sozinho com números fixos (`4` e `9`), conferindo quando ainda não venceu e quando completa a cartela.
- `Bingo` foi testado com mocks de `Caller`, `Cartao` e `Anunciador` no Mockito: o sorteador sempre retorna `7`, o cartão mockado retorna `vencedor() == true`, e no final verifico se `marcar(7)` foi chamado e capturo a lista enviada para `anunciar`.

## Links consultados
- Everyday Mockito: https://www.toptal.com/java/a-guide-to-everyday-mockito
- Repositório `mockito-demo`: https://github.com/bitlama/mockito-demo/
- Bingo Kata: https://agilekatas.co.uk/katas/Bingo-Kata
