# Atividade 4.1 - Repositórios remotos e colaboração

Para conseguir praticar os dois lados da atividade (minha cópia e a cópia de um colega) no terminal, usei um repositório `--bare` (`meu_remoto.git`) fazendo papel de servidor remoto e dois clones locais separados.

## 1. Criando, clonando e renomeando para `r1`

Depois de clonar `meu_remoto` e criar o `readme.md` inicial no remoto com `"Como utilizar este repositório:"`, renomeei o remoto de `origin` para `r1` e conferi com `git remote -v` e `git ls-remote r1`:

```text
$ git remote rename origin r1
$ git remote -v
r1  .../meu_remoto.git (fetch)
r1  .../meu_remoto.git (push)
```

## 2. Buscando alterações e trabalhando localmente

Rodei `git fetch r1` e `git merge r1/main` para trazer o `readme.md`. Depois acrescentei `"1. Leia o Livro Pro Git para revisar os comandos"` e fiz o commit local, ficando um commit à frente de `r1/main`.

## 3. Compartilhando e enviando mudanças (`push` e `fetch`)

No segundo clone (simulando o colega), puxei do remoto; no meu clone adicionei esse segundo repositório com `git remote add colega ...`, inclui `"2. Pratique os comandos com as atividades propostas"` no `readme.md`, commitei e mandei para o remoto com `git push r1 main`. Depois fiz uma alteração no clone do colega, dei `push` de lá e puxei de volta no meu repositório com `git fetch r1` + `git merge r1/main`.

## 4. Trabalhando com branches remotos (`dev1`, `dev2`, `pull` e `fixes`)

Criei o ramo local `dev1`, editei o `readme.md`, fiz commit e enviei configurando o rastreamento (`-u`):

```text
$ git checkout -b dev1
$ git commit -m "Edita readme.md em dev1"
$ git push -u r1 dev1
branch 'dev1' set up to track 'r1/dev1'.

$ git branch -vv
* dev1 0a4e2c5 [r1/dev1] Edita readme.md em dev1
  main 6c1e992 [r1/main] Colega adiciona item 3 ao readme.md
```

No segundo clone, acompanhei `dev1`, criei `dev2` e também mandei uma edição nova na `main`. De volta no meu clone, atualizei a `main` com `git pull r1 main`, criei a branch `fixes`, editei o `readme.md`, enviei para `r1`, fiz merge na `main` e apaguei `fixes` tanto local quanto remotamente:

```text
$ git branch -d fixes
$ git push r1 --delete fixes
 - [deleted]         fixes
```

## Links consultados
- Pro Git (Trabalhando de forma remota): https://git-scm.com/book/pt-br/v2/Fundamentos-de-Git-Trabalhando-de-Forma-Remota
- Pro Git (Branches remotos): https://git-scm.com/book/pt-br/v2/Branches-no-Git-Branches-remotos
