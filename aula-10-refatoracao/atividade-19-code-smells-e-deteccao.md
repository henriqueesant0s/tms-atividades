# Atividade 10.1 - Detecção de Code Smells

## 1. Code Smells em projetos anteriores e como melhorar

Dando uma olhada em projetos que fiz antes (como o `TCD-ALGORITMOS-II` e os laboratórios de Algoritmos II em C), deu para achar alguns smells bem fáceis de reconhecer agora:
- Long Method: o `main.c` do trabalho de busca e ordenação misturava menu, leitura de opções, chamada dos algoritmos e gravação do `log.txt` tudo no mesmo bloco. Daria para melhorar quebrando com *Extract Method* em funções menores para cada parte.
- Magic Numbers: vários tamanhos fixos de vetor e códigos numéricos de opção no `switch` (`1`, `2`, `3`, `0`) soltos no código. Ficaria bem mais claro trocando por constantes simbólicas (`#define` ou `enum`).
- Duplicated Code: trechos bem parecidos para abrir arquivo `.txt`, conferir se deu erro e percorrer vetores aparecendo repetidos. Daria para centralizar em uma função utilitária.
- Switch grande: blocos longos de `switch/case` para escolher qual algoritmo rodar. Em Java/OO isso costuma ficar mais limpo usando polimorfismo (uma interface comum para cada estratégia).

## 2. Exemplos reais em projetos open-source no Git

1. **Apache Commons Lang (PR #1512):** https://github.com/apache/commons-lang/pull/1512  
   Aponta *Long Method* no método `CompareToBuilder.reflectionCompare` e *Duplicated Code* em validações repetidas na classe `Fraction`. Na solução, a parte de comparação por reflexão foi extraída para um método auxiliar (`internalReflectionCompare`) e as checagens de denominador foram centralizadas.

2. **Qt Base (caso citado em Blincoe et al., EMSE 2022):** https://kblincoe.github.io/publications/2022_EMSE_CodeReview.pdf#page=24  
   Na revisão de código do Qt Base, identificaram *Duplicated Code* repetido nos dois caminhos de um `if/else`. A correção sugerida foi tirar o trecho igual para fora do bloco condicional (*Consolidate Duplicate Conditional Fragments*).

## 3. Ferramentas para detectar Code Smells

| Ferramenta | Linguagens | Smells que ajuda a detectar |
| :--- | :--- | :--- |
| SonarQube | Java, C/C++, JS, Python, C#, etc. | Código duplicado, métodos muito longos/complexos, classes grandes, listas longas de parâmetros, código morto e `switch` incompleto. |
| PMD | Java, JS, XML, etc. | Código duplicado (CPD), *Long Method*, *God Class* (classe grande), *Long Parameter List*, *Data Class* e variáveis/imports sem uso. |
| SpotBugs | Java (via bytecode) | Código morto, comparações redundantes, má gestão de recursos e problemas de encapsulamento. |
| Checkstyle | Java | *Long Method*, *Large Class*, excesso de parâmetros, *Magic Numbers* e problemas de padronização/complexidade. |

## Links consultados
- Refactoring Guru (Code Smells): https://refactoring.guru/pt-br/refactoring/smells
- Apache Commons Lang PR #1512: https://github.com/apache/commons-lang/pull/1512
- SonarQube / PMD / SpotBugs / Checkstyle: https://docs.sonarsource.com/sonarqube/latest/ , https://pmd.github.io/ , https://spotbugs.github.io/ e https://checkstyle.org/
