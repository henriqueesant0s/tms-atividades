# Atividade 2.2 - Git Katas básicos

Anotações dos seis katas iniciais do repositório `eficode-academy/git-katas` executados no terminal.

## 1. Basic Commits
Rodei o setup do kata, criei `arquivo.txt`, fiz o primeiro commit, adicionei outra linha e fiz o segundo commit:

```text
$ git add arquivo.txt && git commit -m "Adiciona arquivo.txt"
$ git add arquivo.txt && git commit -m "Atualiza arquivo.txt"
$ git log --oneline
ffd1f5c Atualiza arquivo.txt
990d9da Adiciona arquivo.txt
```

## 2. Basic Staging
Adicionei uma alteração de `file.txt` no Stage e logo em seguida editei o mesmo arquivo de novo sem rodar `git add`. O `git status -s` mostrou `MM file.txt`. Quando fiz o commit, só a parte que estava no Stage foi salva; a segunda edição ficou pendente (` M file.txt`) e entrou em outro commit.

## 3. Tags (`git-tag`)
No commit inicial do exercício, criei uma tag leve (`git tag v0.1`) e uma anotada (`git tag -a v1.0 -m "Versao 1.0 anotada"`). Com `git tag -l` apareceram todas e com `git show v1.0 --no-patch` deu para ver os metadados extras da tag anotada.

## 4. Ignore
O kata cria arquivos que não devem ser versionados (como `*.s` e `foo.txt`). Criei o `.gitignore` com esses padrões, fiz commit dele e verifiquei no `git status -s` que só o arquivo válido (`file1.txt`) continuou aparecendo.

## 5. Amend
O setup deixou um commit só com `foo.txt` e esqueceu `bar.txt` solto na pasta. Adicionei `bar.txt` e corrigi o commit anterior sem criar outro no histórico:

```text
$ git add bar.txt
$ git commit --amend -m "Commit atualizado com arquivo esquecido"
[master 85f7f89] Commit atualizado com arquivo esquecido
 2 files changed, 2 insertions(+)
```

## 6. Basic Cleaning
Havia arquivos temporários (`README.txt~`, `src/myapp.c~`, pasta `obj/`) não rastreados. Primeiro listei o que seria apagado com `git clean -n -d` e depois confirmei a limpeza com `git clean -f -d`.

## Referência
- Git Katas (Eficode Academy): https://github.com/eficode-academy/git-katas
