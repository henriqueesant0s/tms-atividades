# Atividade 5.2 - Tipos de teste, histórico e plano de testes

## 1. Tipos de teste, ferramentas e artefatos

| Tipo | O que testa | Técnicas / ferramentas | Artefatos |
| :--- | :--- | :--- | :--- |
| Exploratório | Achar falhas navegando livremente pelo sistema | Mapas mentais, anotações de sessão | Roteiro curto de sessão e relato de bugs |
| Unidade | Uma função ou classe isolada | JUnit, pytest, Jest (valores limites e equivalência) | Código de teste e relatório Surefire/cobertura |
| Integração | Comunicação entre módulos e banco de dados | JUnit, Spring Test, Postman | Logs e relatório de integração |
| API | Endpoints, status HTTP, JSON e autenticação | Postman, Insomnia, REST Assured | Coleções de requisições e relatório de asserções |
| Sistema | Aplicação inteira de ponta a ponta | Selenium, Cypress, Playwright | Scripts E2E, prints e log de execução |
| Aceitação | Se o sistema atende o que o cliente/negócio pediu | Cucumber (BDD), checklists de homologação | Cenários `.feature` e registro de aceite |
| Usabilidade | Facilidade de uso e clareza da interface | Testes com usuários, heurísticas de Nielsen, Lighthouse | Relatório de problemas de UX e sugestões |
| Desempenho | Tempo de resposta e carga com vários usuários | Apache JMeter, k6 | Gráficos de tempo de resposta, erro e req/s |
| Segurança | Vulnerabilidades e brechas de acesso | OWASP ZAP, SonarQube, revisão de código | Relatório de vulnerabilidades por risco |
| Confiabilidade | Estabilidade rodando por bastante tempo | JMeter/k6 em testes longos e monitoramento | Histórico de quedas, uso de memória e uptime |
| Regressão | Ver se mudanças novas quebraram o que já funcionava | Reexecução da suíte no GitHub Actions / Jenkins | Relatório comparando builds anteriores |
| Recuperação | Se o sistema volta ao normal após queda/falha | Simulação de queda de banco/rede e restore de backup | Tempo de retorno e checagem dos dados |
| Configuração | Comportamento em SOs, navegadores e máquinas diferentes | Docker, matrizes no CI, testes em vários navegadores | Tabela de compatibilidade por ambiente |

## 2. Exemplos de relatórios de execução (3 tipos)

### Teste de Unidade (Maven Surefire / JUnit)
Saída da suíte de estudos deste repositório rodando `mvn test`:

```text
[INFO] Running br.ufu.tms.CalculadoraEStringsTest
[INFO] Running br.ufu.tms.UsuarioEKatasTest
[INFO] Running br.ufu.tms.DublesETddTest
[INFO] Tests run: 45, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Teste de API (Postman / Newman)
Em um relatório do Newman aparecem a coleção rodada, o total de requisições, quantas asserções passaram/falharam e o tempo médio de resposta (por exemplo, `POST /users` com e-mail duplicado retornando `500` quando o esperado era `409`).

### Teste de Desempenho (JMeter / k6)
Nos relatórios de carga do JMeter ou k6 ficam registrados a quantidade de usuários simulados, tempo médio e P95 de resposta, requisições por segundo e percentual de falhas para conferir se o sistema aguentou dentro da meta.

## 3. Histórico, Google, autores e plano de testes

- Primeiras iniciativas: nos anos 50 e 60 testar era praticamente a mesma coisa que depurar (rodar o programa e consertar o que quebrava). Só no fim dos anos 70, principalmente depois do livro *The Art of Software Testing* (1979), teste passou a ser tratado como uma atividade planejada para encontrar defeitos. Depois vieram os frameworks xUnit/JUnit nos anos 90 e a integração contínua.
- Testes no Google: pelo livro *Software Engineering at Google*, os próprios devs escrevem a maior parte dos testes unitários junto com o código, e times menores de engenharia de testes cuidam das ferramentas, infraestrutura e testes maiores. Eles separam em testes pequenos (unitários), médios (integração) e grandes (sistema), priorizando muitos testes rápidos rodando o tempo todo.
- Autores de referência: Glenford Myers (*The Art of Software Testing*), Marcio Delamaro (*Introdução ao Teste de Software*) e James Whittaker (*How Google Tests Software*).
- O que entra em um plano de testes: objetivo, o que vai ou não ser testado (escopo), riscos principais, tipos de teste e ferramentas, ambiente e massa de dados, cronograma, responsáveis, critérios para encerrar os testes e como registrar os bugs encontrados.

## Links consultados
- Software Engineering at Google (cap. 11): https://abseil.io/resources/swe-book/html/ch11.html
- OWASP Testing Guide: https://owasp.org/www-project-web-security-testing-guide/
- Vídeo dos slides: https://www.youtube.com/watch?v=oLc9gVM8FBM
