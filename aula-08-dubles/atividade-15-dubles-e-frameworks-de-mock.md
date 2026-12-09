# Atividade 8.1 - Dublês de teste e frameworks de mock

## Proposta da atividade

Distinguir tipos de dublês e comparar formas de usá-los para isolar dependências em testes.

## Resolução

| Dublê | Uso | Exemplo |
|---|---|---|
| Dummy | Preencher parâmetro que não será consultado | objeto vazio passado a um construtor |
| Fake | Implementação simplificada que funciona | repositório em memória para teste |
| Stub | Fornecer respostas predefinidas | serviço que devolve uma taxa fixa |
| Spy | Registrar chamadas reais para inspeção posterior | serviço decorador que guarda mensagens enviadas |
| Mock | Definir expectativa sobre chamada e argumento | verificar que `salvar(usuario)` foi chamado uma vez |

Um teste unitário de pedido pode usar stub para fixar a disponibilidade do estoque e mock para verificar que o pagamento foi solicitado. Um fake de repositório é útil em testes de domínio; um dummy só satisfaz a assinatura. O teste deve verificar comportamento relevante sem acoplar-se a detalhes internos desnecessários.

### EasyMock e Mockito

Ambos permitem criar mocks e configurar respostas/expectativas. Em EasyMock, o ciclo típico configura expectativas, entra em modo replay, executa o sistema e verifica as chamadas. Mockito permite configurar stubs com `when(...).thenReturn(...)` e verificar interações com `verify(...)`; também oferece captor de argumentos e suporte a anotações. Mock excessivo torna o teste frágil: preferir testar o resultado e reservar verificações de interação para efeitos externos importantes.

## Conclusão

Os dublês têm finalidades diferentes. A escolha do tipo deve refletir a necessidade do cenário e preservar foco no contrato que a classe precisa cumprir.

## Referências

- [Mockito documentation](https://site.mockito.org/).
- [EasyMock documentation](https://easymock.org/).
- [Martin Fowler - Test Double](https://martinfowler.com/bliki/TestDouble.html).
