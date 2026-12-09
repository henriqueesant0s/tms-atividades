# Atividade 2.1 - Fundamentos do Git e versionamento

## Proposta da atividade

Praticar a criação de repositórios, registro de alterações e consulta do histórico; compreender o uso de `.gitignore`, comandos de recuperação, tags e versionamento semântico.

## Resolução

### Esquema de versões

Para uma aplicação pública, adotaria `MAJOR.MINOR.PATCH`: uma mudança incompatível aumenta `MAJOR`; uma funcionalidade compatível aumenta `MINOR`; uma correção compatível aumenta `PATCH`. Assim, `1.0.0` é a primeira versão estável, `1.1.0` adiciona uma funcionalidade e `1.1.3` representa a terceira correção dessa linha. Se depois houver uma nova funcionalidade, a sequência passa a `1.2.0`; uma quebra de API pode iniciar `2.0.0`. Pré-lançamentos podem ser identificados, por exemplo, como `2.0.0-rc.1`.

Seguindo todos os passos do exercício dos slides: parto de `1.0.0`; uma funcionalidade compatível gera `1.1.0`; três correções geram `1.1.3`; duas funcionalidades compatíveis e duas correções levam a `1.3.2`; uma mudança incompatível inicia `2.0.0`; depois, uma funcionalidade e duas correções resultam em `2.1.2`. A regra é incrementar um componente por lançamento e zerar os componentes à direita quando se incrementa MAJOR ou MINOR.

### Instalação, configuração e primeiro repositório

No Windows, instalaria o Git for Windows e verificaria `git --version`, `git --help` e `git config --list --show-origin`. A configuração de identidade pode ser local ao exercício:

```bash
git config user.name "Nome do aluno"
git config user.email "aluno@example.com"
git config core.editor "notepad"
```

Três projetos de interesse para observar no GitHub: `junit-team/junit5` (framework de testes Java), `apache/commons-lang` (biblioteca Java) e `eficode-academy/git-katas` (exercícios de Git). Em cada clone, `git status -sb`, `git log --oneline -5` e `git remote -v` mostram o branch, histórico recente e remoto.

Num diretório `hellogit`, `git init` cria `.git/`; `git status` indica branch inicial e arquivos ainda não rastreados. Um `Hello.java` mínimo pode conter `class Hello { public static void main(String[] args) { System.out.println("Hello World"); } }`. Depois de `git add Hello.java` e `git commit -m "Adiciona Hello World"`, `git status` fica limpo. Alterar o texto, verificar `git diff`, preparar e commitar cria uma segunda versão do arquivo.

### Fluxo de trabalho básico

```bash
git init
git status
git add Hello.java
git commit -m "Adiciona exemplo Hello World"
git diff
git log --oneline --decorate
```

O diretório de trabalho contém as edições atuais; `git add` prepara uma fotografia no *staging area*; `git commit` grava essa fotografia no histórico. `git diff` mostra mudanças ainda não preparadas e `git diff --staged` mostra o que entrará no próximo commit.

### Arquivos ignorados e recuperação

Para os padrões `!lib.a`, `/TODO`, `build/` e `doc/*`: `!lib.a` reabilita um arquivo antes ignorado por outra regra; `/TODO` ignora o arquivo TODO na raiz; `build/` ignora diretórios com esse nome; `doc/*` ignora o conteúdo diretamente dentro de `doc`. Um `.gitignore` com `*.tmp` faz um novo `hello.tmp` aparecer como ignorado. O padrão não retira do índice arquivos que já estejam rastreados; para isso é preciso removê-los do índice, por exemplo `git rm --cached arquivo`.

Para observar diferenças: após mudar `Hello.java`, `git diff` mostra a edição não preparada e `git diff --staged` fica vazio. Depois de `git add`, a mesma mudança aparece em `git diff --staged`. Se o arquivo for editado novamente, haverá uma versão staged e outra unstaged simultaneamente. `git mv hello.txt hello.md` registra um rename que pode ser confirmado no status/diff.

Para consultar histórico, `git log --oneline --graph --all` resume os ramos e commits. A consulta dos slides limita autor e datas: `git log --pretty="%h - %s" --author=gitster --since="2008-10-01" --before="2008-11-01" --no-merges -- t/`; ela filtra commits do autor no intervalo e subdiretório indicados.

Para corrigir o último commit antes de compartilhá-lo, adicionaria `referencias.md` e usaria `git add referencias.md; git commit --amend --no-edit`. O commit anterior é substituído por outro identificador. `git restore --staged reparo.md` tira a edição do índice sem apagá-la; `git restore reparo.md` descarta a edição local e recupera a versão comprometida. Para desfazer commit já publicado, `git revert` é mais seguro porque acrescenta um novo commit compensatório.

### Tags

Tags nomeiam pontos importantes do histórico, em geral versões publicadas. `git tag v1.0.0` cria uma tag leve; `git tag -a v1.0.0 -m "Versão 1.0.0"` cria uma tag anotada com mensagem e metadados. `git tag --list 'v1.1.*'` filtra nomes; `git show v1.0.0` inspeciona a referência. Para enviar uma tag: `git push origin v1.0.0`.

Em repositórios públicos, as tags permitem consultar exatamente qual commit corresponde a cada release. A diferença principal é que a tag anotada inclui autor/data/mensagem e pode ser assinada; a tag leve funciona como uma referência simples. Antes de mover uma tag publicada, confirmaria a política do projeto, pois consumidores podem já depender dela.

### Exercícios de staging, amend e limpeza

O estado de uma mudança é descrito por três áreas: diretório de trabalho, índice (*staging*) e histórico. `git restore --staged` altera somente o índice; `git restore` descarta a mudança local. Para limpeza de arquivos não rastreados, primeiro rodaria `git clean -n` e `git clean -n -d`; só em repositório descartável e após revisar a lista executaria `git clean -f -d`. Arquivos ignorados exigem cuidado separado (`-x`), pois podem conter saídas locais úteis.

## Conclusão

Commits pequenos e mensagens claras facilitam revisão e recuperação. O versionamento semântico comunica o impacto de uma mudança, enquanto tags ligam um nome legível ao commit publicado.

## Referências

- Git: [Getting Started](https://git-scm.com/book/en/v2/Getting-Started-About-Version-Control), [gitignore](https://git-scm.com/docs/gitignore), [git-tag](https://git-scm.com/docs/git-tag), [git-revert](https://git-scm.com/docs/git-revert).
- [Semantic Versioning 2.0.0](https://semver.org/).
