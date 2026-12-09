# Atividade 1.2 - Características e Aspectos de Qualidade

## Proposta da atividade

Levantar exemplos reais de softwares que marcaram positivamente pela qualidade e outros que deixaram uma impressão ruim pela falta dela. A partir dessa comparação, responder às quatro perguntas sobre características comuns, aspectos que definem qualidade, possíveis melhorias e em quais pontos esses problemas poderiam ser corrigidos.

---

## Exemplos escolhidos

### Bons exemplos de software
- **Git:** ferramenta rápida, confiável e previsível no dia a dia. Mesmo lidando com históricos grandes e várias ramificações, raramente corrompe dados, funciona offline e tem documentação muito clara.
- **Visual Studio Code:** abre rápido mesmo em máquinas intermediárias, raramente trava a ponto de perder arquivos editados, possui atalhos consistentes e atualizações frequentes que normalmente não quebram o fluxo de trabalho.
- **PostgreSQL:** banco de dados muito estável, com mensagens de erro diretas quando alguma consulta ou restrição falha, ótimo desempenho e comportamento consistente entre versões.

### Maus exemplos de software
- **Portais acadêmicos ou governamentais antigos em época de pico (matrícula/inscrição):** costumam cair ou travar justamente nos dias de maior acesso, perdem a sessão do usuário no meio do preenchimento de formulários longos e exibem erros genéricos de servidor sem indicar se a solicitação foi salva ou não.
- **Softwares utilitários de impressoras domésticas:** instaladores pesados, interfaces lentas e confusas, falhas frequentes para reconhecer o equipamento na rede local e mensagens de erro que não ajudam a destravar a fila de impressão.
- **Aplicativos de atendimento ou serviços que só usamos por falta de alternativa:** exigem repetir os mesmos dados várias vezes, fecham sozinhos em determinadas telas e muitas vezes recebem atualizações visuais sem corrigir bugs antigos das funções básicas.

---

## Respostas às questões

### 1. Quais são as características comuns a esses softwares?
Nos softwares considerados bons, aparecem sempre pontos parecidos: estabilidade (não travam nem perdem o trabalho do usuário), tempo de resposta rápido, interface ou comandos previsíveis, mensagens claras quando algo dá errado e evolução cuidadosa, sem que uma nova versão estrague o que já funcionava.

Já nos maus exemplos, o padrão costuma ser o oposto: lentidão ou queda quando muitas pessoas acessam ao mesmo tempo, telas pouco intuitivas, perda de estado no meio de uma tarefa, erros vagos ("erro inesperado, tente mais tarde") e a sensação de que o usuário está testando o sistema em produção por falta de outra opção.

### 2. Quais aspectos definem as questões de qualidade?
A comparação mostra que qualidade não depende apenas de o programa "ter a função pedida", mas de um conjunto de aspectos técnicos e de uso:
- **Adequação funcional:** entregar corretamente o que o usuário precisa fazer, sem cálculos ou fluxos quebrados.
- **Confiabilidade e tolerância a falhas:** continuar operando de forma consistente e proteger os dados do usuário mesmo quando ocorre algum imprevisto.
- **Usabilidade (facilidade de interação):** permitir que a pessoa entenda a tela ou os comandos sem esforço excessivo e sem cair em armadilhas da interface.
- **Desempenho:** responder em tempo aceitável e suportar o volume esperado de acessos e dados.
- **Segurança:** proteger informações e sessões contra acessos indevidos ou corrupção.
- **Manutenibilidade:** ter código organizado e testado internamente, permitindo que a equipe corrija defeitos e evolua o sistema sem gerar novos bugs a cada entrega.

### 3. O que poderia ser feito para melhorar?
Nos softwares problemáticos, várias melhorias práticas fariam diferença direta:
- Criar suítes automatizadas de testes unitários, de integração e de regressão para impedir que funcionalidades básicas quebrem após mudanças.
- Executar testes de carga e estresse antes de datas críticas conhecidas (como abertura de matrículas ou prazos fiscais), ajustando infraestrutura, fila e cache com antecedência.
- Revisar a experiência do usuário com testes de usabilidade simples, salvando rascunhos parciais de formulários e substituindo códigos de erro crus por orientações claras do que fazer.
- Reduzir funcionalidades supérfluas que deixam o sistema pesado (muito comum em utilitários de hardware) e focar na estabilidade do fluxo principal.

### 4. Onde os pontos falhos poderiam ser corrigidos?
Essas falhas não nascem todas na hora de programar; por isso a correção precisa acontecer em diferentes etapas do ciclo de desenvolvimento:
- **Levantamento de requisitos:** entender o contexto real de uso, incluindo picos de acesso, limites de conexão e perfil dos usuários finais.
- **Projeto e arquitetura:** planejar desacoplamento, persistência segura de sessão, tratamento padronizado de exceções e interfaces mais limpas antes de sair codificando.
- **Implementação e revisão técnica:** adotar padrões de código, revisões entre colegas (*code review*) e análise estática para evitar gambiarras que dificultam a manutenção futura.
- **Testes e validação antes da liberação:** validar cenários felizes e cenários de erro em ambiente de homologação parecido com o real.
- **Operação e manutenção contínua:** monitorar logs e métricas em produção para identificar gargalos cedo e corrigir a causa raiz dos problemas relatados pelos usuários.
