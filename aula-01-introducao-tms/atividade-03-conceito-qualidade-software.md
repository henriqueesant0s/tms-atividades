# Atividade 1.3 - Conceito de Qualidade de Software

## Proposta da atividade

Comparar as definições de Qualidade de Software apresentadas por Pressman e por Hirama, formular uma definição própria a partir do que foi discutido em aula e explicar como esses conceitos ajudam na prática tanto para avaliar um software já existente quanto para construir um novo sistema com qualidade.

---

## 1. Comparação entre as visões de Pressman e Hirama

Pressman define qualidade de software apoiado em três pilares: uma **gestão de qualidade efetiva** (processos organizados, práticas de engenharia de software, controle de mudanças e revisões técnicas), a entrega de um **produto útil** (confiável, sem erros e atendendo requisitos explícitos e implícitos) e a geração de **valor mensurável** tanto para quem produz (menos retrabalho, suporte e manutenção corretiva) quanto para quem utiliza (agilidade nos processos e retorno prático ou financeiro).

Hirama, por sua vez, enxerga a qualidade a partir do atendimento equilibrado às **expectativas dos diferentes envolvidos (*stakeholders*)** no projeto: desenvolvedores buscam métodos e padrões claros de construção; gerentes precisam de previsibilidade em estimativas de esforço, prazo e custo; usuários esperam facilidade de uso e compreensão; clientes focam no atendimento às regras de negócio dentro do orçamento e cronograma; e equipes de apoio dependem de gerência de configuração e integridade entre versões.

### O que há em comum
- Ambos deixam claro que qualidade não se resume a "código sem erro de compilação", envolvendo ao mesmo tempo o **produto entregue**, o **processo de desenvolvimento** e as **pessoas envolvidas**.
- Os dois autores reconhecem requisitos explícitos e implícitos (como facilidade de uso para o usuário final e organização interna para a equipe técnica).
- Nos dois pontos de vista, prazo, custo, controle de mudanças e facilidade de manutenção fazem parte da qualidade, e não são assuntos separados da programação.

### O que há de diferente
- **Foco principal:** Pressman organiza o conceito em uma cadeia de causa e efeito voltada a engenharia e resultado de negócio (boa gestão de processo gera um produto útil, que por consequência entrega valor mensurável).
- **Perspectiva multipapel:** Hirama detalha o problema pelo olhar das pessoas e papéis do projeto, deixando evidente que "qualidade" significa coisas diferentes conforme quem avalia o sistema (um sistema pode parecer ótimo para o usuário na tela, mas ser péssimo para o desenvolvedor manter ou ter estourado todas as estimativas do gerente).

---

## 2. Definição própria de Qualidade de Software

Qualidade de software é a capacidade de um sistema resolver de forma correta, segura e fácil o problema real de quem o utiliza, tendo sido construído por meio de um processo organizado e previsível que mantenha o código testável, compreensível e simples de evoluir ao longo do tempo, gerando benefício concreto sem virar um peso constante de retrabalho e correções para a equipe.

---

## 3. Aplicação prática dos conceitos vistos

### 3.1. Para avaliar a qualidade de um software existente
Os conceitos de Pressman e Hirama evitam que a avaliação fique presa apenas à aparência da interface:
- **Olhando para o produto e usuários/clientes:** permite checar se o sistema realmente cumpre os requisitos de negócio, se apresenta falhas frequentes em produção, se é fácil de operar e se traz ganho real de tempo ou resultado para quem usa.
- **Olhando para o código, desenvolvedores e manutenção:** orienta medir o esforço gasto com correção de bugs e chamados de suporte (o "valor mensurável" citado por Pressman). Se qualquer ajuste pequeno demora semanas, quebra outras telas ou não tem controle de versões confiável, a avaliação aponta baixa qualidade interna mesmo que o sistema esteja rodando.
- **Olhando para a gestão:** ajuda a verificar se as entregas seguem prazos e custos minimamente previsíveis ou se a equipe vive apagando incêndios no improviso.

### 3.2. Para construir um novo software com qualidade
Na criação de um projeto do zero, esses aspectos funcionam como guia desde o início:
- **Alinhamento das expectativas desde a concepção (Hirama):** permite levantar não só o que o cliente pediu em termos de funções, mas também requisitos não funcionais dos usuários (usabilidade, desempenho), padrões técnicos da equipe de desenvolvimento e limites de prazo/custo da gerência.
- **Estruturação do processo de trabalho (Pressman):** incentiva definir controle de versão, gerência de mudanças, revisões técnicas de código e automação de testes logo nas primeiras entregas, evitando o caos conforme o projeto cresce.
- **Foco em manutenibilidade futura:** faz a equipe pensar na vida útil do software depois do lançamento, escrevendo código modular e testado para que futuras manutenções custem menos e preservem o valor do produto.
