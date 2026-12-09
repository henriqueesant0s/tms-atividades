# Atividade 1.5 - Modelos de Maturidade de Processos

## Proposta da atividade

Pesquisar sobre os modelos de maturidade de processos CMMI e MPS.BR, explicando o significado de cada nível e suas implicações práticas nas empresas, como funciona a capacitação para adotá-los, quais benefícios trazem e exemplos reais de organizações certificadas.

---

## 1. Níveis de 1 a 5 no CMMI e implicações para as empresas

O **CMMI** (*Capability Maturity Model Integration*), criado originalmente pelo *Software Engineering Institute* (SEI/CMU) e hoje mantido pelo *CMMI Institute / ISACA*, classifica a maturidade dos processos de uma organização em cinco níveis evolutivos:

- **Nível 1 - Inicial (*Initial*):** os processos são improvisados, pouco documentados e reativos. O sucesso de um projeto depende quase inteiramente do esforço individual ("heroísmo") de alguns profissionais, o que gera atrasos frequentes, estouro de orçamento e qualidade imprevisível.
- **Nível 2 - Gerenciado (*Managed*):** a empresa passa a planejar e acompanhar cada **projeto** individualmente. Requisitos, cronogramas, custos, configuração (controle de versões) e garantia da qualidade básica são controlados, evitando o caos, embora cada equipe ainda possa trabalhar de um jeito diferente.
- **Nível 3 - Definido (*Defined*):** a maturidade deixa de ser apenas por projeto e passa a ser **organizacional**. A empresa possui um conjunto padronizado de processos de engenharia e gestão (testes, validação, revisão por pares, gestão de riscos e análise de decisões), que é adaptado de forma consistente para todos os projetos.
- **Nível 4 - Gerenciado Quantitativamente (*Quantitatively Managed*):** a organização passa a controlar seus processos críticos com base em **métricas estatísticas e quantitativas**. Em vez de apenas seguir um padrão, a equipe mede variações de desempenho e qualidade com indicadores numéricos precisos para prever resultados antes da entrega.
- **Nível 5 - Em Otimização (*Optimizing*):** foco permanente em **melhoria contínua e inovação**, usando os dados estatísticos coletados no nível anterior para atacar causas comuns de defeitos, testar novas tecnologias/práticas e elevar constantemente o desempenho da empresa.

**O que isso implica na prática:** subir de nível exige mudança cultural e investimento contínuo. Sair do nível 1 para o 2 e 3 tira a empresa do improviso e dá previsibilidade comercial; já chegar aos níveis 4 e 5 exige alta disciplina na coleta de métricas, sendo mais comum em grandes fábricas de software ou áreas de missão crítica.

---

## 2. O modelo brasileiro MPS.BR (Níveis G ao A)

O **MPS.BR** (*Melhoria de Processo do Software Brasileiro*), coordenado pela **Softex** desde 2003, é totalmente compatível com normas internacionais (como ISO/IEC 12207) e equivalente ao CMMI, mas divide o caminho de evolução em **sete níveis (de G até A)**:

- **Nível G - Parcialmente Gerenciado:** primeiro degrau formal; foca no básico essencial para organizar projetos (Gerência de Projetos e Gerência de Requisitos).
- **Nível F - Gerenciado:** equivale ao **Nível 2 do CMMI**; acrescenta Gerência de Configuração, Garantia da Qualidade, Medição e Aquisição.
- **Nível E - Parcialmente Definido:** inicia a transição para processos padronizados da empresa, incluindo Reutilização, Gerência de Recursos Humanos e Definição do Processo Organizacional.
- **Nível D - Largamente Definido:** fortalece as disciplinas técnicas de Engenharia de Software, incorporando Verificação, Validação, Projeto e Construção do Produto, Integração do Produto e Desenvolvimento de Requisitos.
- **Nível C - Definido:** equivale ao **Nível 3 do CMMI**; completa a maturidade organizacional incluindo Gerência de Riscos e Análise de Decisão.
- **Nível B - Gerenciado Quantitativamente:** equivale ao **Nível 4 do CMMI**, introduzindo controle estatístico de desempenho dos processos.
- **Nível A - Em Otimização:** equivale ao **Nível 5 do CMMI**, voltado à análise causal de problemas e melhoria contínua baseada em dados.

**Implicações para empresas brasileiras:** no CMMI, o salto direto para o Nível 2 ou do Nível 2 para o 3 costuma ser caro e demorado demais para micro, pequenas e médias empresas. Ao quebrar essa jornada em degraus intermediários (G, E e D) com custos de avaliação bem menores e possibilidade de apoio financeiro/cooperado, o MPS.BR permite que empresas menores colham resultados práticos cedo e evoluam passo a passo sem travar a operação.

---

## 3. Como uma empresa se capacita e quais os benefícios

### Processo de capacitação e implantação
1. **Diagnóstico inicial (*Gap Analysis*):** avaliação da situação atual da empresa frente aos requisitos do nível desejado (por exemplo, Nível G ou F no MPS.BR, ou Nível 2/3 no CMMI).
2. **Apoio especializado e treinamento:** contratação de uma consultoria credenciada (no caso do MPS.BR, uma **Instituição Implementadora - II** habilitada pela Softex; no CMMI, parceiros licenciados pelo CMMI Institute) para capacitar desenvolvedores, testadores e gerentes.
3. **Definição e adaptação dos processos:** criação de fluxos enxutos, templates, critérios de teste, ferramentas de controle de versão e gestão de tarefas aderentes à rotina real da empresa.
4. **Aplicação em projetos reais:** execução dos novos processos em projetos-piloto e projetos regulares para gerar histórico e evidências reais de uso.
5. **Avaliação oficial:** auditoria conduzida por avaliadores independentes credenciados (método MA-MPS no Brasil ou avaliação oficial CMMI Appraisal), que verificam artefatos e entrevistam as equipes para conceder a certificação (com validade temporária, geralmente de 3 anos).

### Principais benefícios
- Maior previsibilidade de prazos e custos nos contratos;
- Redução de retrabalho, bugs em produção e dependência exclusiva de funcionários específicos;
- Facilidade para integrar novos membros na equipe graças a processos e padrões claros;
- Vantagem competitiva comercial, já que diversas licitações públicas, grandes bancos e clientes internacionais exigem comprovação de maturidade em CMMI ou MPS.BR.

---

## 4. Exemplos de empresas certificadas

Como as certificações possuem prazo de validade (em geral 3 anos) e são renovadas por unidade de negócio, tanto a Softex quanto o CMMI Institute mantêm diretórios públicos oficiais das avaliações vigentes. Alguns exemplos conhecidos com atuação no Brasil incluem:

- **TIVIT:** multinacional brasileira de tecnologia e nuvem certificada em **CMMI-DEV Nível 3** em sua operação de soluções digitais.
- **Cast Group e Stefanini:** grandes empresas brasileiras de desenvolvimento e sustentação de sistemas com amplo histórico de avaliações em níveis elevados de **CMMI (Níveis 3 a 5)** e **MPS.BR** em suas fábricas de software para atender contratos corporativos e governamentais.
- **Basis Tecnologia da Informação e Sankhya (unidades e parceiros de desenvolvimento):** exemplos recorrentes no ecossistema nacional com avaliações registradas em níveis do **MPS.BR (MPS-SW / MPS-SV)** voltadas à padronização de engenharia e serviços de software.

---

## Referências consultadas

- Softex - Programa MPS.BR e lista oficial de empresas avaliadas: https://mpsbr.softex.br/
- Softex - Guias Gerais MPS de Software (MPS-SW): https://softex.br/mpsbr/
- Software Engineering Institute (SEI / CMU): https://www.sei.cmu.edu/
- CMMI Institute / ISACA - Published Appraisal Results (PARS): https://cmmiinstitute.com/pars/
- TIVIT - Certificações e Governança (CMMI-DEV Nível 3): https://www.tivit.com/
