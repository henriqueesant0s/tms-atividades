# Atividade 5.2 - Tipos, histórico e planejamento de testes

## Proposta da atividade

Comparar tipos de teste, técnicas e ferramentas, reconhecer artefatos de execução e resumir a evolução da prática de testes.

## Resolução

| Tipo | Objetivo e exemplo | Técnica/ferramenta possível | Artefato |
|---|---|---|---|
| Unitário | Verificar uma função ou classe isolada | JUnit, pytest; valores-limite e partições de equivalência | Código de teste e relatório de execução |
| Integração | Verificar interação entre módulos ou serviços | Testcontainers, REST Assured; contratos e casos de erro | Logs, relatório e evidência da resposta |
| Sistema / ponta a ponta | Avaliar fluxos completos na aplicação | Playwright ou Selenium; cenário de compra | Passos, capturas e resultado |
| Aceitação | Verificar critérios do usuário/negócio | Cenários BDD e validação com stakeholders | Critérios aprovados e registro de aceite |
| Regressão | Verificar que mudanças não quebraram funções existentes | Reexecução automatizada da suíte relevante | Comparação entre execuções |
| Desempenho | Avaliar latência e capacidade sob carga | k6 ou JMeter; carga gradual e pico | Relatório de latência, throughput e erros |
| Segurança | Procurar vulnerabilidades e uso indevido | OWASP ZAP; análise dinâmica e revisão | Achados classificados por risco |

Uma ferramenta pode apoiar vários tipos; a escolha depende do sistema, custo de manutenção, ambiente e risco. O relatório de teste deve registrar versão, ambiente, dados usados, casos executados, aprovado/reprovado, defeitos associados e limitações conhecidas.

### Exemplos didáticos de relatórios

| Execução | Registro mínimo de resultado |
|---|---|
| Unitário - calculadora | versão `1.0.0`; 12 casos; 12 aprovados, 0 reprovados; ambiente Java/JUnit; duração 0,2 s |
| Integração - API de cadastro | versão `1.0.0-rc.1`; 8 casos; 7 aprovados, 1 reprovado; `POST /users` retornou HTTP 500 ao receber e-mail duplicado; defeito `BUG-12` |
| Desempenho - busca | build `2026.11.18`; 50 usuários virtuais por 10 min; latência P95 de 240 ms; taxa de erro 0,3%; critério P95 < 300 ms atendido |

Os números são exemplos de preenchimento, não medições de um sistema executado. Um relatório real precisa apontar artefatos reproduzíveis, como saída do runner, logs, configuração de carga e dados de ambiente.

### Evolução e plano

As primeiras iniciativas de teste acompanhavam a própria execução dos programas e eram muitas vezes confundidas com depuração: executar exemplos, localizar a causa de um resultado incorreto e corrigir o programa. Com a expansão de sistemas e equipes, teste e depuração passaram a ser tratados como atividades distintas, e a verificação/validação ganhou planejamento, documentação e participação de papéis especializados. Mais tarde, automação e integração contínua permitiram repetir verificações em cada mudança. A experiência do Google Web Server descrita no livro *Software Engineering at Google* exemplifica essa transição organizacional: testes passaram a fazer parte das mudanças e eram executados continuamente. A responsabilidade permanece compartilhada: testar cedo não elimina a necessidade de validar o sistema com usuários e em condições representativas.

Um plano enxuto especifica: objetivo, escopo, itens a testar, riscos, abordagem e tipos, ambiente, dados, cronograma, papéis, critérios de conclusão, formato dos relatórios e processo de triagem de defeitos.

## Conclusão

Não existe um único teste que cubra todos os riscos. Uma estratégia combina níveis e técnicas, mantendo registros que permitam repetir e interpretar os resultados.

## Referências

- ISTQB: [Foundation Level syllabus](https://www.istqb.org/certifications/certified-tester-foundation-level).
- [Software Engineering at Google - Testing Overview](https://abseil.io/resources/swe-book/html/ch11.html).
- OWASP: [Web Security Testing Guide](https://owasp.org/www-project-web-security-testing-guide/).
- Playwright: [Documentation](https://playwright.dev/docs/intro); k6: [Documentation](https://grafana.com/docs/k6/latest/).
