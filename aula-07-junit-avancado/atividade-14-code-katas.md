# Atividade 7.2 - Code Katas

Resumo dos seis Code Katas propostos nas práticas complementares da Aula 7, implementados em `Katas.java` e `Bingo.java` dentro de [`exemplos-java`](../exemplos-java/README.md):

1. Roman Numerals: converte inteiros de `1` a `3999` para romano (`1994 -> MCMXCIV`, `4 -> IV`) e de romano de volta para inteiro, lançando exceção em entradas inválidas como `"XLAC"` ou fora do intervalo.
2. Fizz Buzz: testa primeiro múltiplo de `15` (`FizzBuzz`), depois de `3` (`Fizz`), depois de `5` (`Buzz`), devolvendo o número em string nos demais casos.
3. Rock Paper Scissors: enum `Jogada` (`PEDRA`, `PAPEL`, `TESOURA`) com função que retorna `"A"`, `"B"` ou `"EMPATE"`.
4. Bingo: estrutura de cartela (`CartaoBingo`) e coordenação das rodadas (`Bingo`), aprofundada na Aula 8 com dublês de teste.
5. Berlin Clock: valida `hora`, `minuto` e `segundo` e monta as cinco linhas de lâmpadas (`Y`/`R`/`O`) do relógio de Berlim.
6. Kata09 (Back to the Checkout): soma os itens do carrinho aplicando preço promocional por lote (por exemplo, 3 unidades do item `A` por `15.0` no lugar de `6.0` cada) e rejeitando produto desconhecido.

Todos os casos válidos e de erro estão cobertos em `UsuarioEKatasTest.java` e `DublesETddTest.java`.

## Links consultados
- Agile Katas: https://agilekatas.co.uk/katas
- CodeKata (Kata09): http://codekata.com/kata/kata09-back-to-the-checkout/
