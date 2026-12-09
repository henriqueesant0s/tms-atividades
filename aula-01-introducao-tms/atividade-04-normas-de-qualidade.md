# Atividade 1.4 - Normas de Qualidade

## Proposta da atividade

Pesquisar sobre os modelos e normas de qualidade apresentados em aula (fatores de McCall, ISO/IEC 9126, ISO/IEC 25010, ISO/IEC 12207, ISO/IEC 90003 e a Família SQuaRE atualizada) e responder às quatro questões propostas sobre definição dos aspectos de qualidade, correspondência português/inglês, evolução entre versões e organização interna da família SQuaRE.

---

## 1. Como as normas definem os aspectos de qualidade

As normas técnicas buscam transformar uma ideia subjetiva ("este software parece bom") em um conjunto padronizado e verificável de características e subcaracterísticas.

Nos primeiros modelos clássicos, como o de **McCall (1970)**, a qualidade era agrupada em três grandes eixos do ciclo de vida: **operação do produto** (correção, confiabilidade, eficiência, integridade e usabilidade), **revisão do produto** (manutenibilidade, flexibilidade e testabilidade) e **transição do produto** (portabilidade, reusabilidade e interoperabilidade).

As normas **ISO/IEC** evoluíram essa ideia separando a qualidade em três visões complementares:
- **Qualidade de processo (ex.: ISO/IEC 12207 e ISO/IEC 90003):** define boas práticas para as etapas do ciclo de vida (desenvolvimento, fornecimento, operação e manutenção), partindo do princípio de que um processo bem controlado aumenta a chance de produzir um bom software.
- **Qualidade interna e externa do produto (ISO/IEC 9126 e ISO/IEC 25010):** decompõe o software em características técnicas mensuráveis (como adequação funcional, desempenho, confiabilidade, segurança e manutenibilidade) e suas respectivas subcaracterísticas.
- **Qualidade em uso (ISO/IEC 25010:2011 e ISO/IEC 25019:2023):** avalia o efeito real do sistema quando operado por um usuário dentro de um contexto específico, observando eficácia, eficiência, satisfação e mitigação de riscos.

---

## 2. Tabela de correspondência (Português / Inglês) e definições

A tabela abaixo reúne as características do modelo de qualidade de produto da versão mais recente da **ISO/IEC 25010:2023** (indicando também os termos correspondentes das versões anteriores de 1991/2011) e os principais aspectos de **Qualidade em Uso**:

| Termo em Português | Termo em Inglês | Escopo | Definição resumida |
| :--- | :--- | :--- | :--- |
| Adequação Funcional (antiga *Funcionalidade*) | *Functional Suitability* (*Functionality*) | Produto | Grau em que o software fornece funções que atendem às necessidades declaradas e implícitas sob condições específicas. |
| Eficiência de Desempenho (antiga *Eficiência*) | *Performance Efficiency* (*Efficiency*) | Produto | Desempenho do sistema em relação à quantidade de recursos utilizados (tempo de resposta, uso de CPU/memória e capacidade). |
| Compatibilidade | *Compatibility* | Produto | Capacidade de trocar informações com outros sistemas (interoperabilidade) e compartilhar o mesmo ambiente sem conflitos (coexistência). |
| Capacidade de Interação (antiga *Usabilidade*) | *Interaction Capability* (*Usability*) | Produto | Grau em que diferentes usuários conseguem interagir com o produto de forma eficaz, inclusiva, segura contra erros e fácil de aprender. |
| Confiabilidade | *Reliability* | Produto | Capacidade de operar sem falhas sob condições determinadas por um período especificado (disponibilidade, tolerância a falhas e recuperabilidade). |
| Segurança (da Informação) | *Security* | Produto | Proteção de informações e dados para que pessoas ou sistemas tenham apenas o nível de acesso autorizado (confidencialidade, integridade, autenticidade). |
| Manutenibilidade | *Maintainability* | Produto | Eficácia e eficiência com que o produto pode ser modificado para corrigir defeitos, melhorar desempenho ou adaptar-se a mudanças (modularidade, testabilidade). |
| Flexibilidade (substituiu/ampliou *Portabilidade*) | *Flexibility* (*Portability*) | Produto | Facilidade com que o sistema pode ser adaptado a mudanças de requisitos, contextos de uso, escalas de carga (escalabilidade) ou ambientes de hardware/software. |
| Segurança Operacional / Física | *Safety* | Produto | Capacidade do sistema de evitar estados que coloquem em risco a vida humana, a saúde, bens materiais ou o meio ambiente. |
| Eficácia | *Effectiveness* | Uso | Precisão e completude com que os usuários atingem objetivos específicos ao utilizar o sistema. |
| Satisfação | *Satisfaction* | Uso | Grau em que as necessidades e expectativas do usuário são atendidas na experiência real de uso (utilidade, confiança e conforto). |
| Liberdade de Risco | *Freedom from Risk* | Uso | Capacidade de mitigar riscos potenciais de ordem econômica, à vida/saúde ou ao ambiente decorrentes do uso do sistema. |
| Cobertura de Contexto | *Context Coverage* | Uso | Grau em que o produto pode ser usado com eficácia, eficiência e baixo risco tanto nos contextos previstos quanto em contextos ampliados. |

---

## 3. Mudanças entre as versões das normas e sua relevância

Houve mudanças importantes da **ISO/IEC 9126 (1991)** para a **ISO/IEC 25010 (2011)** e, mais recentemente, para a revisão **ISO/IEC 25010 (2023)** e **ISO/IEC 25019 (2023)**:

1. **Da ISO/IEC 9126 (1991) para a ISO/IEC 25010 (2011):**
   - O modelo passou de 6 para 8 características principais de produto.
   - **Segurança (*Security*)** e **Compatibilidade (*Compatibility*)**, que antes eram apenas subcaracterísticas escondidas dentro de Funcionalidade/Portabilidade, ganharam destaque como características principais.
   - Termos como *Funcionalidade* e *Eficiência* foram refinados para *Adequação Funcional* e *Eficiência de Desempenho*, deixando o escopo mais preciso.

2. **Da ISO/IEC 25010 (2011) para a atualização de 2023 (e ISO/IEC 25019:2023):**
   - O modelo de produto passou de 8 para **9 características**.
   - *Usability* foi reformulada para **Capacidade de Interação (*Interaction Capability*)**, ampliando o foco para incluir acessibilidade/inclusividade, engajamento e novas formas de interação além de telas tradicionais.
   - *Portability* deu lugar à **Flexibilidade (*Flexibility*)**, incorporando conceitos essenciais da computação em nuvem atual, como **escalabilidade (*scalability*)**.
   - Foi criada a característica independente de **Safety (Segurança física/operacional)** separada de *Security* (cibersegurança), reconhecendo o peso atual de softwares embarcados, médicos, automotivos e industriais.
   - A parte de *Qualidade em Uso* foi desmembrada em uma norma própria dedicada, a **ISO/IEC 25019:2023**, acompanhada pela **ISO/IEC 25002:2024** para orientar o uso geral dos modelos.

Essas mudanças são bastante significativas porque acompanham a transformação real da área: nos anos 90 o software rodava isolado em desktops locais; hoje opera integrado via APIs, em nuvem elástica, exposto a ataques constantes na internet e controlando dispositivos físicos críticos.

---

## 4. Por que existem diferentes categorias dentro da Família SQuaRE

A família **SQuaRE** (*Systems and Software Quality Requirements and Evaluation*, série **ISO/IEC 250xx**) foi dividida em categorias numeradas porque definir um modelo teórico de qualidade não basta se a equipe não souber como especificar metas, como medir indicadores no código e como auditar o resultado final. As principais divisões cumprem papéis diferentes e complementares:

- **Gestão da Qualidade (`2500n`, ex.: ISO/IEC 25000 e 25002:2024):** apresenta o vocabulário comum, a arquitetura da família SQuaRE e orientações gerais de planejamento e uso dos modelos.
- **Modelos de Qualidade (`2501n`, ex.: ISO/IEC 25010, 25012 e 25019):** define *o que* é qualidade para produtos de software, qualidade de dados (`25012`) e qualidade em uso (`25019`).
- **Medição da Qualidade (`2502n`):** estabelece *como medir* cada característica por meio de métricas concretas (como densidade de defeitos, tempo médio entre falhas, tempo de resposta, cobertura de testes).
- **Requisitos de Qualidade (`2503n`):** ajuda analistas e clientes a especificarem requisitos de qualidade claros antes e durante o desenvolvimento.
- **Avaliação da Qualidade (`2504n`):** fornece o roteiro prático para desenvolvedores, compradores e avaliadores independentes conduzirem inspeções e emitirem pareceres sobre um sistema.

Separar a família nessas divisões torna a manutenção das próprias normas mais modular e permite que cada profissional consulte exatamente a parte que precisa (por exemplo, um engenheiro de requisitos foca na `2503n`, enquanto uma equipe de QA/testes trabalha diretamente sobre os modelos da `2501n`, as métricas da `2502n` e o processo de avaliação da `2504n`).

---

## Referências consultadas

- ISO/IEC 25010:2023 - Systems and software engineering - SQuaRE - Product quality model: https://www.iso.org/standard/78176.html
- ISO/IEC 25019:2023 - SQuaRE - Quality-in-use model: https://www.iso.org/standard/78177.html
- ISO/IEC 25002:2024 - SQuaRE - Quality model overview and usage: https://www.iso.org/standard/78175.html
- Portal ISO 25000 (SQuaRE): https://iso25000.com/
- PRESSMAN, R. S.; MAXIM, B. R. Engenharia de Software. 9. ed. Porto Alegre: Grupo A, 2021.
