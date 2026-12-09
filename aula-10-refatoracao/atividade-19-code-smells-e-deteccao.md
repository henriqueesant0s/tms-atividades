# Atividade 10.1 - Code smells e ferramentas de detecção

## Proposta da atividade

Identificar sinais de deterioração de design, sugerir melhorias e comparar ferramentas que auxiliam a revisão.

## Resolução

### Exemplos e melhorias

| Code smell | Sinal | Refatoração possível |
|---|---|---|
| Long Method | método mistura validação, cálculo e apresentação | Extract Method |
| Duplicated Code | mesma regra copiada em mais de um lugar | Extract Method/Class |
| Large Class | classe acumula responsabilidades | Extract Class |
| Long Parameter List | muitos parâmetros relacionados | Introduce Parameter Object |
| Feature Envy | método consulta mais dados de outra classe que da própria | Move Method |
| Primitive Obsession | valores de domínio representados sem validação por tipos primitivos | Replace Primitive with Object |

Um smell é indício para investigação, não prova automática de defeito. Antes de alterar o design, é importante entender o comportamento existente e criar testes de caracterização quando o sistema não tem cobertura suficiente.

### Exemplos no histórico de projetos

- **Apache Commons Lang:** na [PR #1512](https://github.com/apache/commons-lang/pull/1512), a descrição propõe extrair parte da lógica de comparação por reflexão de `CompareToBuilder.reflectionCompare` para `internalReflectionCompare` (Long Method) e centralizar verificações repetidas de denominador em `Fraction` (Duplicated Code). O diff da PR mostra a alteração e permite comparar as versões anterior e proposta.
- **Qt Base:** o estudo *Code Smells Detection via Modern Code Review* apresenta, na seção de refatorações para código duplicado, uma revisão do Qt Base em que se sugere mover para fora de condicionais trechos repetidos em seus ramos. O exemplo de comentário e de alteração está reproduzido na [página do estudo](https://kblincoe.github.io/publications/2022_EMSE_CodeReview.pdf#page=24); o artigo também compara projetos de Qt e OpenStack.

Os dois exemplos foram selecionados como evidência de smells identificados durante evolução/revisão de código. O primeiro é uma proposta de refatoração em pull request; a identificação de um smell, por si só, não significa que o trecho tenha causado um defeito.

### Ferramentas

| Ferramenta | Ecossistema | Uso típico |
|---|---|---|
| SonarQube | múltiplas linguagens | regras de qualidade e manutenção, incluindo code smells |
| PMD | Java e outras linguagens | análise estática baseada em regras; algumas regras sinalizam padrões associados a smells |
| Checkstyle | Java | convenções de estilo e estrutura; não é, por si só, detector geral de code smells |
| IDE (Eclipse/IntelliJ) | refatoração assistida | renomear, extrair método/classe, mover membro |

Ferramentas sinalizam padrões com regras próprias; achados devem ser avaliados no contexto do projeto. Métricas e alertas não substituem leitura do código nem revisão por pares.

## Conclusão

Refatorar melhora a estrutura sem mudar o comportamento observável. Testes, pequenas mudanças e revisão dos efeitos são a proteção principal contra regressões.

## Referências

- Martin Fowler: [Refactoring](https://refactoring.com/catalog/).
- Apache Commons Lang: [PR #1512](https://github.com/apache/commons-lang/pull/1512).
- K. Blincoe et al., [Code Smells Detection via Modern Code Review](https://doi.org/10.1007/s10664-022-10106-3).
- SonarQube: [Code Quality](https://docs.sonarsource.com/sonarqube/latest/user-guide/clean-code/).
- PMD: [Rules](https://pmd.github.io/).
- Checkstyle: [Documentation](https://checkstyle.org/).
