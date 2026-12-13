# Atividade 9.2 - Práticas e Katas de TDD

## 1. Cinco exercícios práticos em TDD

Todos estão implementados em `TddExercicios.java` e `Katas.java` e testados em `UsuarioEKatasTest.java` e `DublesETddTest.java` no projeto [`exemplos-java`](../exemplos-java/README.md):

1. Conversor de moedas (`ConversorMoeda`): usa códigos ISO 4217 (`USD`, `EUR`, `BRL`, seguindo as moedas listadas na B3) e traz o nome da moeda em português (`nomeMoeda`). Como a cotação muda o tempo todo, nos testes a taxa é passada por dependência e também simulada com mock do Mockito (`ServicoCambio` em `DublesETddTest.java`).
2. Validador de senhas (`ValidadorSenha`): exige pelo menos 8 caracteres, 1 maiúscula, 1 minúscula, 1 número, 1 símbolo especial e nenhum espaço. Nos testes validei uma senha correta (`"Segura@123"`) e fui quebrando uma regra de cada vez para garantir que todas rejeitam.
3. Arábicos e romanos (`ConversorRomanos`): faz a conversão nos dois sentidos (`1994 <-> MCMXCIV`, `40 <-> XL`) e lança exceção para símbolos inválidos ou fora do padrão como `"XLAC"`.
4. Conversor de unidades (`ConversorUnidades`): cobre comprimento (`m`, `km`, `cm`, `mi`, `in`), peso (`g`, `kg`, `lb`, `oz`) e temperatura (`C`, `F`, `K`), lançando exceção se misturar unidades de categorias diferentes.
5. Jogo da velha (`JogoDaVelha`): tabuleiro 3x3 com alternância de `X` e `O`, detecção de vitória e empate, e rejeição de jogadas em casa já ocupada, fora do tabuleiro ou depois que a partida já acabou.

## 2. Artigo *TDD Katas* e 3 katas praticados

O artigo *Learning Test Driven Development with TDD Katas* (CodeProject) usa a ideia de kata para mostrar que TDD se aprende repetindo problemas pequenos: pensar no caso de teste antes do código, fazer passar do jeito mais simples e só então refatorar.

Seguindo o repositório `garora/TDD-Katas` e os exercícios da aula, pratiquei em ciclos pequenos três katas: **FizzBuzz**, **Roman Numerals** e **Jogo da Velha / Checkout**, sempre adicionando uma regra por vez com teste antes.

## Links consultados
- Moedas B3 / ISO 4217: https://www.b3.com.br/pt_br/produtos-e-servicos/negociacao/moedas/ e https://pt.iban.com/currency-codes
- Artigo TDD Katas: https://www.codeproject.com/Articles/886492/Learning-Test-Driven-Development-with-TDD-Katas
- Repositório TDD-Katas: https://github.com/garora/TDD-Katas/blob/main/KatasReadme.md
