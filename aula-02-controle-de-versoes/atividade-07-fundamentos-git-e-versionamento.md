# Atividade 2.1 - Fundamentos do Git e versionamento

## 1. Gerando versões (SemVer)

Para um projeto novo, eu usaria SemVer (`MAJOR.MINOR.PATCH`): sobe o `MAJOR` quando quebra compatibilidade de API, o `MINOR` quando entram funcionalidades novas compatíveis e o `PATCH` para correções de bugs.

Seguindo a sequência pedida na atividade:
- Primeira versão para o público: `1.0.0` (antes disso, em desenvolvimento interno, dá para usar `0.1.0` ou `1.0.0-beta.1`).
- Com uma nova funcionalidade depois de liberado: `1.1.0`.
- Depois de 3 correções seguidas: `1.1.1`, `1.1.2`, `1.1.3`.
- Depois de 2 funcionalidades compatíveis: `1.2.0`, `1.3.0`.
- Mais 2 correções seguidas: `1.3.1` e `1.3.2` (versão mais recente dessa etapa).
- Com mudança crítica na API: `2.0.0`.
- Na sequência, 1 versão com novas funcionalidades e 2 de correção: `2.1.0`, `2.1.1`, `2.1.2`.

Exemplos reais de termos de versão:
- Alpha: `Python 3.14.0a1`
- Beta: `Firefox Beta` / `Python 3.13.0b1`
- RC: `Linux 6.12-rc1` / `Spring Boot 3.4.0-RC1`
- Stable / GA: `Git 2.47.0`, `Java 21`
- LTS: `Ubuntu 24.04 LTS`, `Node.js 22 LTS`, `Java 21 LTS`

## 2. Instalação, configuração e primeiros passos (`hellogit`)

Conferi a versão do Git no Windows, configurei meu nome/e-mail e testei o `git help`:

```bash
git --version
# git version 2.56.1.windows.1
git config --global user.name "Henrique"
git config --global user.email "henrique.esantos153@gmail.com"
git help commit
```

Dos projetos no GitHub que olhei de exemplo (`eficode-academy/git-katas`, `junit-team/junit5` e `schacon/simplegit-progit`), clonei o `simplegit-progit` para ver os arquivos e a pasta `.git` criada.

Depois criei a pasta `hellogit`, rodei `git init -b main`, criei `Hello.java` em branco e fiz o primeiro commit. Na sequência coloquei o código imprimindo `"Hello World"` e fiz o segundo commit:

```text
$ git add Hello.java
$ git commit -m "Adiciona arquivo Hello.java em branco"
$ git add Hello.java
$ git commit -m "Implementa Hello World em Hello.java"
$ git log --oneline
b0b6507 Implementa Hello World em Hello.java
d4fe758 Adiciona arquivo Hello.java em branco
```

## 3. Ignorando arquivos (`.gitignore`)

O que faz cada linha do exemplo dos slides:
- `!lib.a`: exceção para não ignorar `lib.a`, mesmo se outra regra ignorar `*.a`.
- `/TODO`: ignora `TODO` só na raiz do projeto.
- `build/`: ignora a pasta `build` inteira.
- `doc/*.txt`: ignora `.txt` direto dentro de `doc/`, mas não em subpastas.
- `doc/**/*.pdf`: ignora qualquer `.pdf` dentro de `doc/` em qualquer subpasta.

No `hellogit`, criei `hello.tmp`. Ele apareceu como *Untracked* no `git status`. Depois de colocar `*.tmp` no `.gitignore` e commitar o `.gitignore`, o `hello.tmp` sumiu do `git status`.

## 4. Estados, diferenças, `mv` e `rm`

Mudei o `Hello.java` para imprimir `"Hello Git!"` 10 vezes com um `for`, conferi as linhas alteradas com `git diff` e fiz o commit. Depois criei `hello.txt` com anotações rápidas de Git, commitei, renomeei com `git mv hello.txt hello.md` e depois removi com `git rm hello.md`, acompanhando cada passo com `git status`.

## 5. Histórico (`git log`)

No `simplegit-progit`, testei `git log`, `git log --stat -2`, `git log --pretty=oneline` e `git log --pretty=format:"%h - %an, %ar : %s" --graph`:

```text
* ca82a6d - Scott Chacon, 19 years ago : changed the verison number
* 085bb3b - Scott Chacon, 19 years ago : removed unnecessary test code
* a11bef0 - Scott Chacon, 19 years ago : first commit
```

Já a consulta dos slides no repositório do Git (`git log --pretty="%h - %s" --author=gitster --since="2008-10-01" --before="2008-11-01" --no-merges -- t/`) mostra hash curto e título só dos commits do Junio Hamano (`gitster`) em outubro de 2008, sem merges, que mexeram na pasta de testes `t/`.

## 6. Desfazendo alterações (`--amend` e `restore`)

Criei `reparo.md` explicando `--amend` e fiz o commit. Depois criei `referencias.md` e juntei no mesmo commit usando `git commit --amend --no-edit`, o que gerou um hash novo contendo os dois arquivos.

Na segunda parte, apaguei o conteúdo de `reparo.md` e mandei para o Stage (`git add`). Conferi com `git diff --staged`. Depois escrevi `"Prestes a perder meus dados..."` no arquivo sem dar `add` e comparei com `git diff`. Com `git restore --staged reparo.md` tirei do Stage e com `git restore --worktree reparo.md` voltei o arquivo ao texto original do último commit.

## 7. Tags

Nos repositórios que olhei (`junit5`, `git`), as tags marcam versões seguindo SemVer (`v2.47.0`, `r5.11.0`) e quase sempre são anotadas.

No `hellogit`, testei criar tag anotada (`git tag -a v1.0.0 -m "..."`), tag leve (`git tag v1.0.0-lw`), tag em commit antigo (`git tag -a v0.1.0 d4fe758 -m "..."`) e filtro com `git tag -l "v1.*"`. Rodando `git show`, a diferença ficou bem clara: a anotada guarda quem criou, data e mensagem própria; a leve só aponta direto para o commit.

## Links consultados
- Pro Git (PT-BR): https://git-scm.com/book/pt-br/v2
- SemVer: https://semver.org/lang/pt-BR/
