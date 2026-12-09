# Atividade 1.1 - Outros Casos Notáveis

## Proposta da atividade

Pesquisar sobre outros sete casos de grande repercussão envolvendo falhas e vulnerabilidades em sistemas (além dos exemplos vistos em aula: foguete Ariane 5, tela azul do Windows 98 na COMDEX e máquina de radioterapia Therac-25) e responder às cinco questões propostas nos slides.

---

## Resumo dos casos pesquisados

### 1. Bug do Milênio (virada de 1999 para 2000)
Entre as décadas de 1960 e 1980, como memória e armazenamento eram muito caros e limitados, virou padrão representar os anos usando apenas dois dígitos (`99` em vez de `1999`). Muitos desses sistemas continuaram em uso até o fim do século, o que gerou um problema sério: na chegada do ano 2000, o valor `00` seria interpretado como `1900`, afetando cálculos de datas, juros bancários, faturas, passagens e controles industriais.

Para evitar falhas graves na virada, empresas e governos fizeram um esforço enorme de revisão e manutenção preventiva em sistemas legados durante o fim dos anos 90, com custo global estimado na casa de centenas de bilhões de dólares. Graças a essa correção prévia, não houve um colapso geral em 1º de janeiro de 2000, embora tenham acontecido erros pontuais em sistemas menores que não foram atualizados a tempo.

### 2. Queda do sistema de informática da British Airways (maio de 2017)
Em 27 de maio de 2017, durante um feriado prolongado no Reino Unido, uma falha no fornecimento elétrico seguida por um retorno descontrolado de energia atingiu o data center principal da British Airways, próximo ao aeroporto de Heathrow, danificando servidores físicos. O que transformou o problema local em uma pane global foi que os sistemas de contingência e recuperação (*failover*) não funcionaram como deveriam para assumir a operação.

Sem sistema, a empresa ficou sem check-in, despacho de bagagens, controle operacional de voos, aplicativo e atendimento telefônico. Mais de 700 voos foram cancelados em Heathrow e Gatwick, deixando cerca de 75 mil passageiros retidos e gerando um prejuízo estimado entre 80 e 100 milhões de libras.

### 3. Interrupção do serviço AWS S3 da Amazon (fevereiro de 2017)
No dia 28 de fevereiro de 2017, o serviço de armazenamento S3 da Amazon na região `us-east-1` (Norte da Virgínia) ficou cerca de quatro horas fora do ar. A pane começou durante uma manutenção de rotina para investigar lentidão no subsistema de cobrança: um engenheiro executou um comando para retirar poucos servidores do ar, mas errou a digitação de um dos parâmetros.

Como a ferramenta interna não tinha uma trava que limitasse a quantidade máxima de máquinas removidas de uma vez, o comando derrubou um grupo muito maior de servidores, atingindo também dois subsistemas centrais do S3 (indexação e alocação). Como esses subsistemas não eram reiniciados por completo havia anos e o volume de metadados tinha crescido muito, a subida e checagem de integridade demoraram horas. Vários sites e plataformas que dependiam dessa região caíram juntos, e até o painel de status da própria AWS teve dificuldade para atualizar os avisos porque usava arquivos hospedados no próprio S3 afetado.

### 4. CrowdStrike e Microsoft: apagão da "tela azul" (julho de 2024)
Em 19 de julho de 2024, uma atualização automática de configuração (*Channel File 291*) enviada pela empresa de cibersegurança CrowdStrike para o agente *Falcon Sensor* provocou travamento imediato no Windows. Como esse sensor roda no nível de *kernel* do sistema operacional, um erro lógico na leitura do arquivo (incompatibilidade entre a quantidade de campos enviada na atualização e a esperada pelo driver, gerando leitura inválida de memória) derrubou o sistema com Tela Azul (BSOD) e prendeu as máquinas em loop de reinicialização.

Segundo dados divulgados pela Microsoft, cerca de 8,5 milhões de dispositivos Windows foram atingidos no mundo todo. Como o computador travava antes mesmo de subir a rede, não dava para corrigir remotamente de forma simples: equipes de TI tiveram que entrar em máquina por máquina no Modo de Segurança para apagar o arquivo defeituoso na pasta de drivers. O incidente afetou companhias aéreas, hospitais, bancos, supermercados e emissoras de TV em vários países.

### 5. Falha na atualização da Microsoft de agosto de 2026: PDF/XPS
Nas atualizações cumulativas de agosto de 2026 para Windows 10, Windows 11, Windows Server e .NET Framework, a Microsoft incluiu uma correção de segurança no componente interno `TtfDelta` do .NET para proteger contra falhas de estouro de memória no processamento de fontes. Porém, essa alteração gerou um efeito colateral em aplicações feitas em WPF (*Windows Presentation Foundation*).

Sempre que esses programas tentavam imprimir documentos ou exportar arquivos em PDF e XPS usando certas fontes TrueType bastante comuns (como a Calibri), ocorria uma exceção (`System.IO.FileFormatException`) e a operação falhava. Como solução paliativa até sair uma nova atualização corrigindo o bug, a própria Microsoft orientou adicionar uma configuração no `app.config` desativando temporariamente a proteção recém-criada, o que colocou administradores no dilema entre voltar a imprimir/gerar PDFs ou manter a mitigação de segurança ligada.

### 6. Ni8mare (`CVE-2026-21858`): execução remota de código no n8n
*Ni8mare* foi o nome dado a uma vulnerabilidade crítica (nota máxima CVSS 10.0, identificada como `CVE-2026-21858`) encontrada na plataforma de automação de fluxos de trabalho n8n (versões `1.65.0` anteriores à `1.121.0`). A falha começava em uma confusão no tratamento do cabeçalho `Content-Type` em requisições enviadas a webhooks e formulários públicos, permitindo que um atacante sem autenticação lesse arquivos arbitrários do servidor.

A partir dessa leitura de arquivos locais, o invasor conseguia acessar o banco interno e as chaves de criptografia da instância, forjar um token de administrador e chegar à execução remota de código (RCE) no servidor. Como o n8n costuma concentrar credenciais de banco de dados, tokens e chaves de API de vários sistemas de uma empresa, uma instância vulnerável exposta na internet virava uma porta aberta para comprometer outros serviços da organização, exigindo atualização imediata para a versão `1.121.0` ou superior.

### 7. SEI desligado na UFU (`29/08/2026` a `31/08/2026`)
Entre os dias 29 e 31 de agosto de 2026 (cerca de dois a três dias), o Sistema Eletrônico de Informações da UFU (`www.sei.ufu.br`) ficou fora do ar por medida preventiva de segurança. O desligamento ocorreu logo após um comunicado urgente do TRF4 (órgão responsável pelo desenvolvimento e manutenção nacional do SEI) junto ao MGI alertando sobre uma falha grave de segurança e liberando pacotes de correção.

Para evitar que a brecha fosse explorada enquanto o ambiente ainda estava vulnerável, a equipe de TI da universidade (CTIC/UFU) retirou o sistema do ar para aplicar e validar as atualizações com segurança. Apesar de ter interrompido temporariamente o andamento de processos e protocolos na universidade, a parada preventiva evitou riscos maiores como invasão, vazamento de informações ou alteração indevida de documentos oficiais.

---

## Respostas às questões

### 1. Quais são os principais vilões nessas histórias?
Olhando para todos os casos em conjunto, os maiores problemas não se resumem a um "erro isolado de um programador", mas a falhas no processo de engenharia, testes e manutenção:

- **Falta de testes adequados antes de liberar mudanças:** tanto na CrowdStrike quanto na atualização de agosto de 2026 da Microsoft faltaram testes (de valores limites e de regressão) que pegassem o erro antes de a atualização chegar aos usuários. No caso do Ni8mare, faltaram testes mais rígidos de segurança e validação de entradas HTTP.
- **Ausência de travas contra erro humano:** na AWS S3, um erro de digitação aconteceu, mas o problema real foi a ferramenta administrativa permitir remover uma quantidade crítica de servidores sem exigir confirmação ou impor um limite seguro.
- **Distribuição imediata de atualizações sem etapa gradual:** enviar um arquivo novo de uma só vez para milhões de máquinas rodando em nível de kernel, como ocorreu na CrowdStrike, ampliou demais o alcance da falha.
- **Planos de recuperação e contingência pouco testados na prática:** na British Airways o *failover* não segurou a queda do data center principal, e no S3 fazia anos que uma reinicialização completa não era testada com o tamanho real que o sistema tinha atingido.
- **Dívida técnica e limitações antigas de projeto:** o Bug do Milênio mostrou como um atalho tomado décadas atrás pode virar um problema caro e trabalhoso de manter no futuro.

### 2. O que poderia ser feito para evitar tais problemas?
Algumas práticas diretas de testes, arquitetura e operação poderiam ter evitado ou reduzido bastante o estrago desses incidentes:

- Tratar arquivos de configuração, regras dinâmicas e patches urgentes com o mesmo rigor de código-fonte, passando por baterias automatizadas de testes unitários, de integração e de regressão em ambientes equivalentes ao de produção.
- Adotar liberação gradual de atualizações (*staged rollout* / *canary*), soltando a mudança primeiro em máquinas internas e para uma fatia pequena de clientes, com reversão automática ao detectar travamentos.
- Incluir travas de segurança em scripts e ferramentas operacionais para impedir que um único comando desligue acima de um percentual seguro de servidores.
- Realizar simulações periódicas de falha elétrica, troca para servidores de backup e reinicialização completa para garantir que a recuperação funcione de verdade quando for exigida.
- Aplicar práticas de segurança desde o desenvolvimento (validação rigorosa de entradas, testes de segurança/fuzzing em endpoints públicos e restrição de acesso por VPN/firewall em ferramentas críticas como n8n e sistemas administrativos).

### 3. Como você avalia a qualidade desses softwares?
Boa parte dos sistemas envolvidos (como AWS S3, Windows/.NET e o próprio agente da CrowdStrike) são plataformas robustas, maduras e muito eficientes no uso normal. Porém, esses casos mostram que qualidade de software vai além de cumprir as funcionalidades principais: envolve também confiabilidade, segurança, tolerância a falhas e estabilidade ao receber manutenção.

Nos episódios da CrowdStrike e da atualização de PDF/XPS da Microsoft, houve uma falha clara na qualidade do processo de verificação e entrega de atualizações, já que uma mudança quebrou recursos existentes ou o próprio sistema operacional. No n8n (Ni8mare) e na falha reportada no SEI, o ponto fraco esteve no requisito de segurança, embora a reação rápida de emitir correções e, no caso da UFU, tirar o SEI do ar preventivamente mostre cuidado na manutenção corretiva para preservar a integridade dos dados. Já nos sistemas afetados pelo Y2K e pela pane da British Airways, ficaram evidentes problemas de manutenibilidade do código legado e baixa capacidade de recuperação diante de falhas.

### 4. Qual é a relação entre os casos anteriores?
Todos esses episódios conversam diretamente entre si e repetem, em sistemas atuais e conectados em rede, os mesmos padrões vistos nos três casos apresentados em aula (Ariane 5, Windows 98 na COMDEX e Therac-25):

- **Pequenos defeitos gerando falhas em cadeia:** assim como uma conversão numérica de 64 para 16 bits destruiu o foguete Ariane 5, um campo extra no arquivo da CrowdStrike, um parâmetro digitado errado na AWS S3 e dois dígitos de ano no Y2K causaram impactos enormes.
- **Riscos introduzidos durante manutenção, reuso ou atualização:** no Ariane 5 reaproveitaram código sem testar no novo cenário; na CrowdStrike e no patch da Microsoft de agosto de 2026, atualizações feitas para melhorar ou proteger o sistema acabaram quebrando o que já funcionava, reforçando a importância dos testes de regressão.
- **Dependência de camadas críticas sem redundância efetiva:** a tela azul por falha de driver vista ao vivo no Windows 98 na COMDEX reapareceu em escala mundial no driver de kernel da CrowdStrike; e o risco de falhas atingirem atividades vitais sem uma barreira independente (que foi fatal no Therac-25) aparece tanto na falha de redundância da British Airways quanto na paralisação de hospitais durante o apagão de 2024.
- **Equilíbrio entre segurança, disponibilidade e regressão:** os três casos de 2026 mostram bem os lados desse problema na manutenção de software. Se uma vulnerabilidade grave fica aberta, o servidor pode ser tomado por completo (Ni8mare); para impedir esse risco ao receber um alerta crítico, uma instituição às vezes precisa abrir mão da disponibilidade por alguns dias até atualizar tudo (SEI desligado na UFU); e, se o patch de segurança sai sem testes de regressão suficientes, a própria correção quebra funções importantes do dia a dia (falha de PDF/XPS na Microsoft).

### 5. Quais foram os impactos?
Os impactos atingiram várias áreas diferentes:

- **Financeiros:** gastos globais bilionários na revisão preventiva do Bug do Milênio e nos prejuízos acumulados pelo apagão da CrowdStrike, além de perdas diretas de dezenas de milhões de libras na British Airways e prejuízos por hora parada em empresas que dependiam do AWS S3.
- **Operacionais e de trabalho de TI:** milhares de voos cancelados (British Airways e CrowdStrike), interrupção de serviços online, bloqueio de rotinas de impressão e geração de PDFs em ambientes corporativos (Microsoft ago/2026) e dias de esforço manual de equipes de suporte para recuperar máquinas travadas ou aplicar pacotes urgentes.
- **Sociais e em serviços essenciais:** passageiros presos em aeroportos, atrasos em atendimentos e cirurgias eletivas em hospitais afetados pelo apagão de julho de 2024 e instabilidade em serviços bancários.
- **Institucionais e acadêmicos:** na UFU, os dois a três dias com o SEI desligado pausaram a tramitação de processos, despachos e protocolos administrativos da universidade, sendo um custo operacional assumido para evitar um problema muito mais grave de segurança.
- **Segurança e reputação:** risco alto de roubo de credenciais e invasão de infraestrutura em servidores vulneráveis ao Ni8mare, além de perda de confiança do mercado, queda em ações e desgaste público para empresas envolvidas nos apagões.

---

## Referências consultadas

- Bug do milênio - Wikipédia: https://pt.wikipedia.org/wiki/Bug_do_mil%C3%AAnio
- Falha informática obriga British Airways a cancelar centenas de voos - El País: https://brasil.elpais.com/brasil/2017/05/27/economia/1495880596_299366.html
- AWS Outage That Broke the Internet Caused by Mistyped Command - Data Center Knowledge: https://www.datacenterknowledge.com/outages/aws-outage-that-broke-the-internet-caused-by-mistyped-command
- CrowdStrike e Microsoft: entenda a interrupção cibernética que deu 'tela azul' em vários países - G1: https://g1.globo.com/mundo/noticia/2024/07/19/crowdstrike-falcon-microsoft-apagao-mundo.ghtml
- Falha na atualização Microsoft agosto 2026: PDF/XPS - IBSEC: https://ibsec.com.br/falha-na-atualizacao-microsoft-agosto-2026-pdfxps/
- Vulnerabilidade CVE-2026-21858 (Ni8mare) no n8n - SOC Prime: https://socprime.com/pt/blog/cve-2026-21858-vulnerability/
- Indisponibilidade temporária do Sistema Eletrônico de Informações (SEI) - Comunica UFU: https://comunica.ufu.br/comunicados/2026/08/indisponibilidade-temporaria-do-sistema-eletronico-de-informacoes-sei
