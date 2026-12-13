# Atividade 1.2 - Características e aspectos de qualidade

## Bons e maus exemplos que eu pensei

### Bons exemplos
- Git: uso no dia a dia, é rápido, funciona offline e dificilmente perde histórico.
- VS Code: abre leve, tem atalhos consistentes, extensões que realmente ajudam e raramente trava perdendo arquivo aberto.
- PostgreSQL: banco estável, rápido e com mensagens de erro bem diretas quando alguma query falha.

### Maus exemplos
- Portais acadêmicos ou de inscrição em época de pico: caem justamente quando todo mundo precisa entrar, derrubam a sessão no meio de formulários e mostram erro genérico sem avisar se salvou ou não.
- Programas de impressora doméstica: pesados demais para fazer algo simples, demoram para achar a impressora na rede e travam fila de impressão sem explicar o motivo.
- Aplicativos obrigatórios de serviço/atendimento: fecham sozinhos em certas telas, mudam o visual nas atualizações mas continuam com bugs antigos.

## Respostas

### 1. Quais são as características comuns a esses softwares?
Nos bons exemplos dá para notar estabilidade, resposta rápida, comportamento previsível e cuidado nas atualizações para não estragar o que já funciona. Nos maus exemplos acontece o contrário: lentidão quando aumenta o número de acessos, telas confusas, perda de dados no meio da tarefa e erros genéricos que não ajudam o usuário.

### 2. Quais aspectos definem as questões de qualidade?
Pelo que comparei, qualidade passa por:
- fazer corretamente o que foi pedido (funcionalidade);
- não travar nem perder dados (confiabilidade);
- ser fácil de entender e usar (usabilidade);
- responder rápido mesmo com carga maior (desempenho);
- proteger dados e sessões (segurança);
- ser fácil para a equipe dar manutenção sem gerar bug novo toda semana (manutenibilidade).

### 3. O que poderia ser feito para melhorar?
Nos sistemas problemáticos, ajudaria bastante ter testes automatizados cobrindo os fluxos principais antes de liberar versão nova, fazer testes de carga antes de datas de pico conhecidas (como matrícula), salvar rascunho de formulário para o usuário não perder tudo se a sessão cair e melhorar as mensagens de erro.

### 4. Onde os pontos falhos poderiam ser corrigidos?
Em várias fases, não só no código:
- nos requisitos, mapeando picos de acesso e o perfil real de quem usa;
- na arquitetura e no design das telas, evitando fluxos confusos e código muito acoplado;
- no desenvolvimento e testes, com revisão de código e testes automatizados antes de subir para produção;
- na manutenção, acompanhando logs de erro em produção para corrigir a causa real em vez de só reiniciar servidor.
