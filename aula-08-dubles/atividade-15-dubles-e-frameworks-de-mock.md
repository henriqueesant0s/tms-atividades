# Atividade 8.1 - Dublês de teste e frameworks de mock

## 1. Dummy, Fake e Test Spy (e diferença para Stub e Mock)

- Dummy Object: objeto passado só para preencher um parâmetro obrigatório do método ou construtor, sem ser usado de verdade no teste.
- Fake Object: implementação simples que funciona de verdade, geralmente em memória (como `CartaoBingo` ou um `HashMap` no lugar de um banco de dados), usada só para teste.
- Test Stub: devolve respostas fixas configuradas antes do teste para controlar entradas indiretas da classe testada (ex.: `Caller stub = () -> 4`).
- Test Spy: registra informações sobre as chamadas recebidas (quantas vezes foi chamado, com quais argumentos) para conferir no final do teste.
- Mock Object: além de substituir a dependência, define expectativas de chamada e falha o teste se o método esperado não for invocado do jeito combinado.

## 2. Exemplos testados com EasyMock e Mockito

Em `DublesETddTest.java` rodei três exemplos com **EasyMock** (seguindo o padrão `expect` -> `replay` -> chamada -> `verify`):
1. `andReturn(12).once()` conferindo uma única chamada ao sorteador;
2. `andThrow(new IllegalStateException("sorteio indisponível"))` simulando erro na dependência;
3. `andStubReturn(2)` devolvendo sempre `2` em várias chamadas.

Com **Mockito**, os três recursos que achei mais úteis nos testes foram:
1. stubbing direto com `when(...).thenReturn(...)` sem precisar chamar `replay`;
2. contagem de chamadas com `verify(mock, times(2)).proximo()`;
3. `ArgumentCaptor` para pegar a lista real enviada ao `Anunciador` e conferir quem venceu.

## 3. Comparativo entre EasyMock, JMock e Mockito

| Framework | Como funciona no teste | Ponto forte / observação |
| :--- | :--- | :--- |
| EasyMock | Define `expect`, chama `replay`, executa e valida com `verify`. | Bem rigoroso com chamadas extras, mas o `replay()` deixa o teste mais verboso. |
| JMock | Define expectativas em um bloco antes da execução e valida tudo automaticamente no final. | Bom para validar protocolos rígidos de chamadas, porém tem sintaxe mais pesada e aparece mais em código legado. |
| Mockito | Configura com `when`, executa e checa só o necessário com `verify`. | Mais limpo de ler no JUnit 5, cria stubs, mocks e spies fácil e é o mais comum hoje em Java. |

## Links consultados
- EasyMock: https://easymock.org/getting-started.html
- Mockito: https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html
- JMock: http://jmock.org/
- Martin Fowler (Test Double): https://martinfowler.com/bliki/TestDouble.html
