# Atividade 5.1 - Conceitos, motivações e atores de teste

## 1. Testes em projetos anteriores nos conceitos de Delamaro

Em Algoritmos II, nos laboratórios em C (`conversor.c`, `mstring.c`, `operacoes.c`) e no trabalho de busca e ordenação (`TCD-ALGORITMOS-II`, que lê arquivos `.txt` e grava um `log.txt`), eu testava rodando o programa no terminal com alguns arquivos de entrada e conferindo a saída na mão.

Olhando para a função de busca binária `buscaBinaria(vetor, n, chave)` com os termos da aula:
- Especificação `S(P)`: dado um vetor ordenado de `n` inteiros e uma `chave`, devolver o índice da chave no vetor ou `-1` se não encontrar.
- Domínio de entrada `D(P)`: vetores ordenados de inteiros de tamanho `n >= 0` junto com qualquer inteiro `chave`.
- Domínio de saída `R(P)`: inteiros entre `-1` e `n - 1`.
- Dado de teste: uma entrada concreta, por exemplo `([2, 5, 8, 12], 4, 8)`.
- Caso de teste: o par `<([2, 5, 8, 12], 4, 8), 2>` ou `<([2, 5, 8, 12], 4, 7), -1>`.
- Conjunto de teste `T(P)`: todos os casos que eu rodei (vetor vazio, primeiro elemento, último elemento e número ausente).
- Defeito, erro e falha: se eu escrevo o `while` como `inicio < fim` em vez de `inicio <= fim`, isso é um **defeito** no código. Quando o valor procurado está na última posição e o laço termina antes de checar esse índice, o estado interno fica errado (**erro**) e a função devolve `-1` em vez da posição real (**falha**). No dia a dia a gente acaba chamando tudo de **bug**.

### Artigos encontrados sobre os termos
- Erro: Walia e Carver, *A Systematic Literature Review to Identify and Classify Software Requirement Errors* (Information and Software Technology, 2009) - levanta e classifica os erros humanos cometidos na fase de requisitos.
- Defeito e Falha: Antonia Bertolino, *Software Testing* (SWEBOK, Cap. 5) e *Putting Software Testing Terminology to the Test* - explicam a diferença entre o defeito no código, o erro em execução e a falha observada.
- Bug: Widder e Le Goues, *What is a "bug"?* (2024) - mostra como o termo "bug" na prática depende do que cada envolvido esperava do sistema.

## 2. Motivações: um caso de falha e um de sucesso

- Falha grave ligada a testes: além da CrowdStrike (2024), um caso bem famoso foi o da **Knight Capital** em 2012, quando uma atualização em servidores de negociação reativou um código antigo que não passou por testes completos de implantação e gerou prejuízo de cerca de 440 milhões de dólares em menos de uma hora.
- Relato positivo: no livro *Software Engineering at Google* (capítulo de testes), a equipe do Google Web Server conta que, depois de exigir testes automatizados em toda mudança de código e rodá-los continuamente, o número de correções emergenciais em produção caiu pela metade em um ano, mesmo aumentando o ritmo de entregas.

## 3. Vagas na área de QA e resumo dos vídeos

### Vagas pesquisadas (Júnior, Pleno e Sênior)
- Júnior (`Junior QA Engineer` - Ajax Systems): pede base de testes e ciclo de vida, escrita de casos de teste, APIs REST, bancos de dados, Postman, Swagger e Git.
- Pleno (`Middle Manual QA Backend` - Ajax Systems): pede mais autonomia em testes de backend, protocolos, gRPC, APIs REST e análise de logs.
- Sênior (`Senior QA Engineer` - Gauss Labs): pede mais de 5 anos de experiência, criação de planos e estratégia de teste, métricas de qualidade, automação de regressão e trabalho junto com engenharia e produto.

### O que tirei dos vídeos indicados em aula
Nos vídeos (*Meet Test Engineers at Google*, *Jim Nicholson - Importance of Software Testing* e *Código Fonte TV*), fica claro que empresas maiores não deixam testes só para o final do projeto. O QA hoje entra cedo para entender requisitos, automatizar o que se repete (principalmente APIs e regressão), documentar bugs de forma clara e trabalhar junto dos devs. A tendência é cobrar cada vez mais base técnica e automação, mas sem substituir o olhar crítico do teste exploratório.

## Links consultados
- SWEBOK - Software Testing: https://sceweb.sce.uhcl.edu/helm/SWEBOK_IEEE/data/swebok_chapter_05.pdf
- Walia e Carver (2009): https://doi.org/10.1016/j.infsof.2009.09.004
- Widder e Le Goues (2024): https://arxiv.org/abs/2402.08165
- Software Engineering at Google (cap. 11): https://abseil.io/resources/swe-book/html/ch11.html
- Vídeos: https://www.youtube.com/watch?v=C7OLZf5099Y e https://www.youtube.com/@codigofontetv
- Vagas: Ajax Systems ([Junior](https://jobs.lever.co/ajax/28fa5d04-1ac9-4ce3-bf5a-a1bd3c5cce05), [Middle](https://jobs.lever.co/ajax/a622b567-112e-4825-ba56-450a8c5d6788)) e Gauss Labs ([Senior](https://jobs.lever.co/gausslabs/6f6280a6-99b9-461b-9eec-85866d3a40f6))
