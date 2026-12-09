# Atividade 10.2 - Refatoração manual e assistida por IDE

## Proposta da atividade

Comparar refatorações oferecidas por IDEs, criar exemplos com code smells, preservar comportamento com testes e avaliar o processo manual e assistido.

## Resolução

### Categorias e exemplos

| Categoria | Refatorações representativas | Exemplo de smell tratado |
|---|---|---|
| Composição de métodos | Extract Method, Inline Method | Long Method |
| Mover funcionalidades | Move Method, Move Field | Feature Envy |
| Organização de dados | Encapsulate Field, Replace Data Value with Object | acesso direto/Primitive Obsession |
| Simplificação condicional | Decompose Conditional, Replace Conditional with Polymorphism | condição extensa e repetida |
| Hierarquias | Extract Superclass, Pull Up/Push Down Method | duplicação entre subclasses |

Exemplos pequenos para exercitar cada categoria:

```java
// Composição: extrair o cálculo para calcularSubtotal(itens).
double total(List<Item> itens) {
    double soma = 0;
    for (Item item : itens) soma += item.preco() * item.quantidade();
    return soma;
}

// Mover funcionalidade: mover calcularArea para Retangulo.
class Relatorio { double area(Retangulo r) { return r.largura() * r.altura(); } }

// Organizar dados: substituir (String codigo, int centavos) por ValorMonetario.
record ValorMonetario(String moeda, long centavos) {}

// Simplificar condição: extrair a condição nomeada podeDisponibilizar(pedido).
if (pedido != null && pedido.pago() && pedido.itens().stream().allMatch(Item::emEstoque)) { /* ... */ }

// Hierarquias: substituir switch sobre tipo por método polimórfico em Forma.
double area(Forma forma) { return forma.area(); }
```

Para cada exemplo, um teste de comportamento deve ser escrito antes da transformação: subtotal com vários itens, área conhecida, preservação do valor monetário, aceitação/rejeição da condição e áreas de diferentes formas. Esses casos servem como caracterização para comparar as duas abordagens.

Eclipse, IntelliJ IDEA e Visual Studio Code com suporte Java oferecem operações assistidas como renomear símbolos, extrair métodos e mover membros. O VS Code lista essas ações no menu Refactor/Source Actions; a disponibilidade e o nome exato dependem da linguagem, das extensões instaladas, do tipo de projeto e da versão.

| Operação | Eclipse | IntelliJ IDEA |
|---|---|---|
| Renomear símbolo e referências | assistida, com pré-visualização | assistida, com pré-visualização |
| Extrair método/variável | disponível para seleções válidas | disponível para seleções válidas |
| Mover membro/classe | assistente atualiza referências do projeto | assistente oferece opções para ajustar referências |
| Revisar mudança | comparar diff e executar testes | comparar diff e executar testes |

| Operação | Visual Studio Code (Java Extension Pack) |
|---|---|
| Renomear símbolo | ação Rename, atualiza referências encontradas pelo servidor de linguagem |
| Extrair método/variável | ações Extract Method, Extract Variable e Extract Constant |
| Mover membro/classe | ações Move para método estático/de instância e classe para outro pacote |
| Revisar mudança | conferir o diff e executar a suíte pelo suporte Java/JUnit ou Maven |

O processo manual exige localizar e atualizar referências cuidadosamente. A IDE automatiza parte mecânica e costuma apontar usos afetados; a pré-visualização e revisão do diff continuam necessárias. A matriz compara os recursos documentados nas três ferramentas; não representa uma medição cronometrada nem uma sessão prática realizada em cada IDE. No projeto desta pasta, a suíte Maven/JUnit serviu como verificação automatizada dos exemplos antes e depois da organização do código: 43 testes passaram, sem falhas ou erros. Esse resultado confirma os casos cobertos, não prova equivalência formal de comportamento.

### Processo seguro

1. Criar testes que descrevam o comportamento atual.
2. Aplicar uma mudança estrutural pequena manualmente e revisar o diff.
3. Reexecutar os testes.
4. Repetir o mesmo exemplo com a refatoração assistida no Eclipse.
5. Aplicar a operação equivalente no IntelliJ IDEA e no VS Code e comparar pré-visualização, referências alteradas, número de etapas e clareza.

Refatorações automáticas reduzem erros mecânicos, mas não decidem se a nova abstração é adequada. Para operações em larga escala, conferir o diff completo e compilar/testar antes de integrar.

## Conclusão

Uma IDE ajuda a executar transformações consistentes e a localizar referências, enquanto a decisão de design continua sendo responsabilidade de quem mantém o código. Testes de caracterização protegem as funcionalidades durante a comparação.

## Referências

- Eclipse: [Java Refactoring](https://help.eclipse.org/latest/topic/org.eclipse.jdt.doc.user/concepts/concept-refactoring.htm).
- JetBrains: [Refactoring source code](https://www.jetbrains.com/help/idea/refactoring-source-code.html).
- Visual Studio Code: [Java refactoring and Source Actions](https://code.visualstudio.com/docs/java/java-refactoring).
- Martin Fowler: [Refactoring Catalog](https://refactoring.com/catalog/).
