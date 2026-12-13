# Atividade 11.1 - Técnicas de refatoração e comparativo de IDEs

## 1. Refatorações suportadas em 3 IDEs (por categoria)

Analisei os menus e a documentação de refatoração do **IntelliJ IDEA**, do **Eclipse** e do **VS Code** (com o pacote de Java) dividindo pelas seis categorias da aula:

| Categoria | Técnicas principais | IntelliJ IDEA | Eclipse | VS Code (Java) |
| :--- | :--- | :--- | :--- | :--- |
| 1. Compondo Métodos | Extract Method, Inline Method, Extract Variable | Sim (nativo) | Sim (nativo) | Sim (Extract/Inline Method e Variable) |
| 2. Movendo Recursos | Move Method/Field, Extract Class/Delegate | Sim (nativo) | Sim (nativo) | Parcial (Move membro; Extract Class manual) |
| 3. Organizando Dados | Encapsulate Field, Extract Constant, Replace Data Value | Sim (parcial em Data Value) | Sim (parcial em Data Value) | Parcial (Getters/Setters e Extract Constant) |
| 4. Simplificando Condicionais | Decompose Conditional, Consolidate, Polimorfismo | Sim / parcial em polimorfismo | Parcial (via Extract Method) | Parcial (via Extract Method) |
| 5. Chamadas de Métodos | Rename, Change Signature, Introduce Parameter Object | Sim (exceto Error Code/Query manual) | Sim (exceto Error Code/Query manual) | Parcial (Rename nativo; resto manual) |
| 6. Lidando com Generalização | Pull Up/Push Down, Extract Superclass/Interface, Delegation | Sim (nativo) | Sim (Delegation manual) | Parcial (Extract Interface; resto manual) |

## 2. Exemplos nas 6 categorias de refatoração

Exemplos curtos que representam cada uma das seis categorias (com testes garantindo que o resultado não muda antes e depois):

```java
// 1. Compondo Metodos (Extract Method)
double calcularSubtotal(List<Item> itens) {
    double soma = 0;
    for (Item item : itens) soma += item.preco() * item.quantidade();
    return soma;
}

// 2. Movendo Recursos (Move Method - calculo dentro de Retangulo em vez de Relatorio)
class Retangulo {
    double largura, altura;
    double area() { return largura * altura; }
}

// 3. Organizando Dados (Replace Data Value with Object)
record ValorMonetario(String moeda, long centavos) {}

// 4. Simplificando Condicionais (Decompose Conditional)
boolean podeEnviar(Pedido pedido) {
    return pedido != null && pedido.pago() && pedido.itensEmEstoque();
}

// 5. Simplificando Chamadas de Metodos (Replace Error Code with Exception)
double dividir(double a, double b) {
    if (b == 0.0) throw new ArithmeticException("Divisão por zero");
    return a / b;
}

// 6. Lidando com Generalizacao (Extract Interface / polimorfismo)
interface Forma { double area(); }
```

Nos arquivos de [`exemplos-java`](../exemplos-java/README.md), mantive a suíte JUnit rodando com `mvn test` antes e depois de organizar as classes separadas, garantindo que os 45 testes continuaram passando sem erro.

## 3. Manual vs. assistido por IDE

Fazendo na mão, o maior trabalho é achar todas as referências de um método ou classe e atualizar tudo sem esquecer nenhum import ou teste. Com a IDE fica bem mais seguro e rápido: o **IntelliJ IDEA** e o **Eclipse** têm suporte bem completo para quase todas as categorias e mostram pré-visualização antes de aplicar (no IntelliJ costuma ser ainda mais rápido pelos atalhos de intenção com `Alt+Enter`). Já o **VS Code** resolve bem as refatorações mais comuns do dia a dia (renomear, extrair método/variável/constante e mover), mas deixa as mudanças estruturais maiores para fazer manualmente. Mesmo usando a IDE, sempre vale conferir o `git diff` e rodar os testes logo depois.

## Links consultados
- Refactoring Guru: https://refactoring.guru/pt-br/refactoring/techniques
- IntelliJ IDEA: https://www.jetbrains.com/help/idea/refactoring-source-code.html
- Eclipse: https://help.eclipse.org/latest/topic/org.eclipse.jdt.doc.user/concepts/concept-refactoring.htm
- VS Code (Java): https://code.visualstudio.com/docs/java/java-refactoring
