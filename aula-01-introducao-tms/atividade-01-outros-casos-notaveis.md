# Atividade 1.1 - Outros casos notáveis de falhas em software

Depois de ver em aula os casos do Ariane 5, do Windows 98 na COMDEX e do Therac-25, pesquisei os outros sete casos pedidos nos slides para responder às perguntas propostas.

## Casos pesquisados

### Bug do Milênio (Y2K)
Nos sistemas antigos dos anos 60 a 80, era comum guardar o ano com só dois dígitos para economizar memória (`99` em vez de `1999`). Quando chegou perto da virada para 2000, o risco era o `00` ser lido como `1900` e quebrar cálculos de juros, faturas, datas de vencimento e sistemas públicos. Empresas e governos passaram o final dos anos 90 revisando código legado e gastando bilhões no mundo todo. Por causa dessa correção antes da virada, não deu um colapso geral, mas ainda apareceram alguns bugs pontuais em sistemas que não foram atualizados a tempo.

### Queda do sistema da British Airways (maio de 2017)
Em maio de 2017 houve uma queda e um retorno descontrolado de energia no data center principal da British Airways perto de Heathrow, danificando servidores. O pior é que os sistemas de contingência não assumiram a operação. A companhia ficou sem check-in, despacho de bagagens, controle de voos e aplicativo, cancelou mais de 700 voos, deixou cerca de 75 mil passageiros na mão e teve um prejuízo estimado entre 80 e 100 milhões de libras.

### Interrupção do AWS S3 (fevereiro de 2017)
Em fevereiro de 2017, o serviço S3 da Amazon na região `us-east-1` ficou cerca de 4 horas fora do ar. Um engenheiro estava investigando lentidão na cobrança e errou um parâmetro em um comando de manutenção que deveria desligar poucos servidores. Como a ferramenta não tinha trava limitando quantas máquinas podiam sair do ar de uma vez, acabou derrubando servidores usados pelos subsistemas de índice e alocação. Para piorar, fazia anos que esses subsistemas não eram reiniciados do zero e a subida demorou horas. Vários sites grandes caíram junto, e até o painel de status da própria AWS ficou sem conseguir atualizar os ícones porque dependia do S3.

### Apagão CrowdStrike e Microsoft (julho de 2024)
Em julho de 2024, uma atualização de configuração (`Channel File 291`) do agente Falcon da CrowdStrike derrubou milhões de PCs com Windows no mundo todo com Tela Azul (BSOD) em loop. Como o agente roda no nível de kernel do Windows, um erro na leitura do arquivo (mais campos do que o driver esperava) travava o sistema operacional antes mesmo de conectar na rede. Foram cerca de 8,5 milhões de máquinas afetadas em aeroportos, bancos, hospitais e empresas. Como não dava para corrigir remotamente com o PC travado, o pessoal de TI teve que entrar em modo de segurança máquina por máquina para apagar o arquivo.

### Falha na atualização da Microsoft de agosto de 2026 (PDF/XPS)
Nas atualizações de agosto de 2026 para Windows e .NET Framework, a Microsoft aplicou uma correção de segurança no componente `TtfDelta` para evitar estouro de memória ao processar fontes. Só que essa mudança acabou quebrando a impressão e a exportação para PDF/XPS em programas feitos com WPF quando usavam fontes comuns como Calibri, lançando `System.IO.FileFormatException`. Até sair um patch definitivo, o contorno temporário pedia mexer no `app.config` desligando a proteção nova, o que deixava o administrador tendo que escolher entre imprimir ou manter a correção ativa.

### Ni8mare (`CVE-2026-21858`) no n8n
Ni8mare foi o apelido dado a uma vulnerabilidade crítica (CVSS 10.0) na ferramenta de automação n8n (versões `1.65.0` até antes da `1.121.0`). Por uma falha de tratamento de `Content-Type` em webhooks/formulários públicos, um atacante sem login conseguia ler arquivos internos do servidor, pegar credenciais e chaves de criptografia, forjar acesso de administrador e executar código remoto (RCE). Como o n8n costuma guardar tokens e senhas de várias integrações da empresa, o impacto potencial era muito alto, exigindo atualização urgente para a `1.121.0` ou superior.

### SEI desligado na UFU (29/08/2026 a 31/08/2026)
No fim de agosto de 2026, o SEI da UFU (`www.sei.ufu.br`) ficou fora do ar por 2 a 3 dias por segurança. O TRF4 e o MGI soltaram um alerta urgente informando uma falha grave no sistema e liberando patches de correção. Para não deixar o sistema exposto a ataques, o CTIC da UFU tirou o acesso do ar até aplicar e conferir as atualizações. Isso parou os processos e documentos internos por alguns dias, mas evitou um problema bem pior de vazamento ou invasão.

---

## Respostas às perguntas

### 1. Quais são os principais vilões nessas histórias?
Olhando os casos juntos, quase nunca é só "culpa de um dev". O que mais aparece é falta de teste de regressão e de validação antes de jogar atualização em produção (CrowdStrike, Microsoft PDF/XPS e Ni8mare), ferramenta interna sem trava contra erro humano (AWS S3), atualização liberada para todo mundo de uma vez só, plano de backup/failover que nunca era testado de verdade (British Airways e demora para subir o S3) e decisões antigas de projeto que ficaram difíceis de manter depois (Y2K).

### 2. O que poderia ser feito para evitar tais problemas?
- Rodar testes automatizados (incluindo regressão, valores limites e validação de entrada) não só no código principal, mas também em arquivos de configuração e patches de segurança.
- Liberar atualizações aos poucos (primeiro em ambiente interno e para uma porcentagem pequena de usuários) antes de mandar globalmente.
- Colocar travas de limite e confirmação em comandos administrativos que mexem com servidores em produção.
- Testar periodicamente na prática se o backup, o failover e a reinicialização completa realmente funcionam.
- Restringir exposição de ferramentas críticas na rede (firewall/VPN) e manter rotina de atualização preventiva.

### 3. Como você avalia a qualidade desses softwares?
Sistemas como AWS S3, Windows/.NET e o próprio sensor da CrowdStrike são softwares grandes e confiáveis na maior parte do tempo, mas esses incidentes mostram que qualidade não é só a função principal funcionar. Na CrowdStrike e no patch de PDF/XPS faltou cuidado na parte de testes e entrega de atualizações. No n8n e na brecha do SEI o ponto crítico foi segurança, sendo que na UFU pelo menos houve responsabilidade de tirar o sistema do ar rápido para proteger os dados. Já no Y2K e na British Airways pesaram manutenibilidade e recuperação a falhas.

### 4. Qual é a relação entre os casos anteriores?
Eles repetem em sistemas atuais os mesmos padrões dos casos da aula:
- Um detalhe pequeno derrubando tudo: assim como a conversão de 64 para 16 bits derrubou o Ariane 5, um campo extra na CrowdStrike, um parâmetro digitado errado no S3 ou dois dígitos de ano no Y2K geraram problemas gigantes.
- Mudanças quebrando o que já funcionava: reaproveitar código sem testar no cenário novo (Ariane 5) tem a mesma raiz das atualizações sem teste de regressão da CrowdStrike e da Microsoft em 2026.
- Falha em camada crítica sem proteção extra: a tela azul por driver no Windows 98 na COMDEX apareceu em escala global no kernel com a CrowdStrike, e a falta de barreira de segurança/redundância do Therac-25 aparece na pane da British Airways e nos hospitais parados em 2024.
- Nos casos de 2026 dá para ver bem o equilíbrio difícil entre segurança e disponibilidade: deixar brecha aberta pode levar a invasão total (Ni8mare), fechar preventivamente tira o sistema do ar (SEI na UFU), e soltar correção de segurança sem testar regressão quebra função básica do usuário (Microsoft PDF/XPS).

### 5. Quais foram os impactos?
Teve prejuízo financeiro pesado (bilhões no Y2K e na CrowdStrike, dezenas de milhões de libras na British Airways, horas fora do ar no S3), paralisação de voos, sites e impressão de documentos em empresas, trabalho manual enorme para recuperar computadores travados, transtorno em serviços essenciais como hospitais e bancos, além dos dias sem tramitação de processos na UFU enquanto o SEI atualizava e do desgaste de imagem das empresas envolvidas.

## Links consultados
- Wikipédia (Bug do milênio): https://pt.wikipedia.org/wiki/Bug_do_mil%C3%AAnio
- El País (British Airways): https://brasil.elpais.com/brasil/2017/05/27/economia/1495880596_299366.html
- Data Center Knowledge (AWS S3): https://www.datacenterknowledge.com/outages/aws-outage-that-broke-the-internet-caused-by-mistyped-command
- G1 (CrowdStrike): https://g1.globo.com/mundo/noticia/2024/07/19/crowdstrike-falcon-microsoft-apagao-mundo.ghtml
- IBSEC (Microsoft ago/2026 PDF/XPS): https://ibsec.com.br/falha-na-atualizacao-microsoft-agosto-2026-pdfxps/
- SOC Prime (Ni8mare / CVE-2026-21858): https://socprime.com/pt/blog/cve-2026-21858-vulnerability/
- Comunica UFU (SEI): https://comunica.ufu.br/comunicados/2026/08/indisponibilidade-temporaria-do-sistema-eletronico-de-informacoes-sei
