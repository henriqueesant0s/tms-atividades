# Atividade 5.1 - Conceitos, motivações e atores de teste

## Proposta da atividade

Relacionar experiências de projeto com os conceitos de erro, defeito e falha; discutir por que testar e observar responsabilidades profissionais ligadas à qualidade.

## Resolução

### Conceitos

- **Erro humano:** ação ou decisão incorreta durante especificação, implementação ou operação.
- **Defeito (fault):** imperfeição introduzida em um artefato, como uma condição de limite incorreta no código.
- **Falha (failure):** comportamento observado que não atende ao esperado durante a execução. Um defeito pode permanecer latente até que certas entradas o ativem.
- **Bug:** termo informal frequentemente usado para defeito; em conversas cotidianas também pode nomear o comportamento incorreto percebido.

Exemplo: um requisito ambíguo leva a uma condição `idade > 18` quando o sistema deveria aceitar `idade >= 18` (erro na interpretação e defeito no código). Ao informar idade 18, a aplicação recusa o cadastro (falha observável).

Como leituras acadêmicas relacionadas aos termos, selecionei: *A Systematic Literature Review to Identify and Classify Software Requirement Errors*, que organiza erros em requisitos; Antonia Bertolino, *Software Testing* (SWEBOK), que discute a terminologia de teste e a distinção entre falha observável e causa interna; *Putting Software Testing Terminology to the Test*, que analisa inconsistências de taxonomias e termos; e Widder e Le Goues, *What is a "bug"? On subjectivity, epistemic power, and implications for software research*, que discute por que “bug” depende do comportamento pretendido e nem sempre tem uma definição objetiva.

### Motivações para testar

Testes dão evidência sobre comportamento, ajudam a localizar regressões e reduzem o custo de corrigir defeitos antes de disponibilizar uma mudança. Não provam ausência de defeitos: o resultado vale para os cenários executados e para o ambiente observado. Como exemplo negativo, o relatório da CrowdStrike sobre a atualização Channel File 291 descreve como uma configuração defeituosa chegou à distribuição apesar das camadas de validação e teste existentes. Como exemplo positivo, o capítulo de engenharia do Google relata que, após a equipe do Google Web Server exigir testes automatizados para mudanças e executá-los continuamente, o número de liberações emergenciais caiu pela metade em um ano, mesmo com aumento de mudanças. O relato mostra uma experiência da empresa, não uma garantia de que a mesma métrica se repetirá em qualquer projeto.

### Papéis na qualidade

| Papel | Responsabilidade frequente | Habilidades que aparecem em vagas de QA |
|---|---|---|
| QA/Test Analyst | Planejar cenários, explorar requisitos, documentar defeitos e colaborar na prevenção | Técnicas de teste, comunicação, rastreabilidade e ferramentas de gestão |
| QA Automation / SDET | Construir automação confiável e integrá-la ao fluxo de desenvolvimento | Programação, APIs, automação web, CI e análise de falhas |
| Senior QA / Test Lead | Definir estratégia, riscos, métricas e orientar a equipe | Arquitetura de testes, mentoria, priorização e coordenação entre áreas |

Nas descrições de vagas consultadas em 09/12/2026, a posição **Junior QA Engineer (QA Server Department)** da Ajax Systems pede fundamentos de teste e ciclo de vida, documentação, REST API e bancos de dados; cita Postman, Swagger/OpenAPI, Git e Jenkins como diferenciais ou ferramentas de trabalho. A vaga **Middle Manual QA Backend** da mesma empresa acrescenta autonomia no teste de backend e trabalho com protocolos, gRPC e APIs. A posição **Senior QA Engineer** da Gauss Labs pede cinco ou mais anos de experiência, planejamento de estratégia e planos, definição de métricas, automação de regressão e colaboração entre equipes. As três vagas são em outros países e ilustram perfis, não o mercado brasileiro inteiro. As exigências variam por empresa e não há uma fronteira universal entre níveis.

### Síntese dos vídeos indicados nos slides

- **Meet Test Engineers at Google:** a apresentação da equipe destaca que engenharia de testes em escala envolve conhecer uma base de código grande, procurar pontos frágeis e criar maneiras deliberadas de encontrar problemas. Isso aproxima a função de engenharia e prevenção, não apenas da execução manual de casos.
- **Jim Nicholson - Importance of Software Testing:** a mensagem central é tratar teste como parte importante do desenvolvimento para revelar riscos e comportamentos incorretos antes que atinjam usuários. O teste reduz incerteza, mas não promete ausência total de defeitos.
- **Código Fonte TV - O que faz um analista de testes?** e **Como ser um Analista QA de Sucesso!:** os vídeos apresentam QA como trabalho de compreender requisitos, planejar e executar verificações, comunicar defeitos com clareza e colaborar com desenvolvimento. Conhecimento técnico, pensamento crítico e comunicação aparecem juntos.

Em conjunto, os materiais mostram empresas integrando testes ao ciclo de engenharia, com automação e exploração de riscos. Espera-se de quem atua em QA que aprenda o domínio, priorize riscos, documente evidências reproduzíveis e trabalhe com a equipe. A tendência é maior participação de QA em automação, APIs, CI e prevenção, sem eliminar testes exploratórios e entendimento de negócio.

### Plano de teste resumido

Para o cadastro de usuário, definiria objetivo e escopo, riscos (duplicidade, dados inválidos, exposição de senha), ambiente, dados, cenários positivos e negativos, responsáveis, critérios de entrada/saída e forma de registrar resultados. A execução deve relacionar cada caso ao requisito e incluir evidência suficiente para reprodução.

## Conclusão

Testes ajudam a encontrar defeitos e avaliar riscos, enquanto qualidade é responsabilidade compartilhada entre desenvolvimento, QA, produto e operação.

## Referências

- ISTQB: [Glossary](https://glossary.istqb.org/en_US/search/) e [Foundation Level syllabus](https://www.istqb.org/certifications/certified-tester-foundation-level).
- A. Bertolino, [Software Testing (SWEBOK, Chapter 5)](https://sceweb.sce.uhcl.edu/helm/SWEBOK_IEEE/data/swebok_chapter_05.pdf).
- *A Systematic Literature Review to Identify and Classify Software Requirement Errors*, [Information and Software Technology](https://doi.org/10.1016/j.infsof.2009.09.004).
- *Putting Software Testing Terminology to the Test*, [McMaster University repository](https://prod-ms-be.lib.mcmaster.ca/server/api/core/bitstreams/77948ecc-65a4-4443-aaba-3469388187b1/content).
- D. G. Widder e C. Le Goues, [What is a "bug"?](https://arxiv.org/abs/2402.08165).
- [Software Engineering at Google - Testing Overview](https://abseil.io/resources/swe-book/html/ch11.html).
- CrowdStrike: [Channel File 291 Incident RCA](https://www.crowdstrike.com/en-us/blog/channel-file-291-rca-available/).
- Vídeo [Meet Test Engineers at Google](https://www.youtube.com/watch?v=C7OLZf5099Y).
- Vídeos do [Código Fonte TV](https://www.youtube.com/@codigofontetv/search?query=analista%20QA) indicados pelos slides.
- Vagas consultadas: Ajax Systems [Junior QA](https://jobs.lever.co/ajax/28fa5d04-1ac9-4ce3-bf5a-a1bd3c5cce05), [Middle QA](https://jobs.lever.co/ajax/a622b567-112e-4825-ba56-450a8c5d6788); Gauss Labs [Senior QA](https://jobs.lever.co/gausslabs/6f6280a6-99b9-461b-9eec-85866d3a40f6).
