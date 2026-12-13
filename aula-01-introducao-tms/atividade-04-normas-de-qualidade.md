# Atividade 1.4 - Normas de qualidade

## 1. Como as normas definem os aspectos de qualidade

Em vez de ficar no "acho que o sistema está bom", os modelos e normas dividem qualidade em critérios mais objetivos. Lá atrás, McCall (1970) separou os fatores em operação do produto (correção, confiabilidade, eficiência, integridade e usabilidade), revisão (manutenibilidade, flexibilidade e testabilidade) e transição (portabilidade, reusabilidade e interoperabilidade).

As normas ISO seguiram esse caminho separando qualidade de processo (como a ISO/IEC 12207 para o ciclo de vida e a ISO/IEC 90003 ligada à ISO 9001), qualidade do produto (ISO/IEC 9126 e ISO/IEC 25010) e qualidade em uso (ISO/IEC 25019), avaliando tanto o software por dentro quanto o resultado real para o usuário.

## 2. Correspondência português / inglês e definições

Tomando como base a ISO/IEC 25010:2023 (produto) e a ISO/IEC 25019:2023 (uso):

| Português | Inglês | Definição curta |
| :--- | :--- | :--- |
| Adequação funcional (antes Funcionalidade) | Functional Suitability | Quanto o sistema entrega as funções corretas e completas para o que foi pedido. |
| Eficiência de desempenho (antes Eficiência) | Performance Efficiency | Relação entre desempenho (tempo de resposta, capacidade) e recursos gastos (CPU, memória). |
| Compatibilidade | Compatibility | Capacidade de trocar dados com outros sistemas e dividir ambiente sem conflito. |
| Capacidade de interação (antes Usabilidade) | Interaction Capability (Usability) | Facilidade de aprender, operar, evitar erro do usuário e incluir diferentes perfis de uso. |
| Confiabilidade | Reliability | Operar sem falhas, manter disponibilidade e conseguir se recuperar quando algo dá errado. |
| Segurança da informação | Security | Proteger dados e acessos contra uso indevido (confidencialidade, integridade, autenticidade). |
| Manutenibilidade | Maintainability | Facilidade de entender, testar e alterar o código para corrigir bugs ou evoluir. |
| Flexibilidade (substituiu Portabilidade) | Flexibility (Portability) | Facilidade de adaptar o sistema a novos ambientes, requisitos ou escalas de uso (escalabilidade). |
| Segurança operacional/física | Safety | Evitar situações em que o software coloque em risco pessoas, bens ou o ambiente. |
| Eficácia (em uso) | Effectiveness | Quanto o usuário consegue concluir o objetivo dele corretamente. |
| Satisfação (em uso) | Satisfaction | Confiança, conforto e utilidade percebidos por quem usa. |
| Liberdade de risco (em uso) | Freedom from Risk | Redução de riscos financeiros, à saúde/segurança ou ambientais durante o uso. |
| Cobertura de contexto (em uso) | Context Coverage | Funcionar bem tanto nos cenários previstos quanto em situações extras de uso. |

## 3. Mudanças entre versões das normas

Sim, mudou bastante ao longo do tempo:
- Da ISO 9126 (1991) para a ISO 25010 (2011): subiu de 6 para 8 características de produto porque Segurança e Compatibilidade deixaram de ser detalhes internos e viraram características principais.
- Da 25010 (2011) para a revisão de 2023: passou para 9 características. Usabilidade virou Capacidade de Interação (trazendo acessibilidade e engajamento), Portabilidade virou Flexibilidade (incluindo escalabilidade, bem comum hoje com nuvem) e entrou Safety separada de Security (pensando em sistemas médicos, carros e indústria). Além disso, Qualidade em Uso foi separada na ISO/IEC 25019:2023 e a ISO/IEC 25002:2024 ficou para explicar como usar os modelos.

São mudanças bem relevantes porque refletem como o software mudou desde os anos 90: hoje quase tudo roda conectado, em nuvem, integrado com APIs e lidando com dados e sistemas físicos críticos.

## 4. Por que existem várias categorias dentro da Família SQuaRE

A família SQuaRE (série ISO/IEC 250xx) é dividida em blocos porque só listar características não resolve o problema todo na prática:
- `2500n` (Gestão): vocabulário comum e guia geral da família (ex.: 25000 e 25002).
- `2501n` (Modelos): define o que é qualidade de produto, de dados e em uso (25010, 25012, 25019).
- `2502n` (Medição): define como medir cada atributo com métricas concretas.
- `2503n` (Requisitos): orienta como especificar requisitos de qualidade no projeto.
- `2504n` (Avaliação): mostra o passo a passo para auditar e avaliar um software pronto.

Dividir assim facilita atualizar cada parte sem mexer na norma inteira e deixa cada equipe ir direto no documento que precisa.

## Links consultados
- ISO/IEC 25010:2023: https://www.iso.org/standard/78176.html
- ISO/IEC 25019:2023: https://www.iso.org/standard/78177.html
- ISO/IEC 25002:2024: https://www.iso.org/standard/78175.html
- Portal ISO 25000: https://iso25000.com/
