# Atividade 4.2 - Git Katas de recuperação e histórico

Anotações dos cinco katas da Aula 4.2 executados a partir do repositório `eficode-academy/git-katas`.

## 1. Basic Stashing
Havia edições pendentes em `file.txt` e `fix.txt`. Salvei tudo temporariamente no stash, conferi o `git status` limpo e depois trouxe de volta:

```text
$ git stash push -m "Alteracoes em andamento"
$ git stash list
stash@{0}: On master: Alteracoes em andamento
$ git stash pop
```

## 2. Detached HEAD
O setup colocou o repositório com `HEAD` solto direto no commit `A` (`a739eda`). Fiz um commit nesse estado (`9fe7902`) e depois salvei criando uma branch nova (`git checkout -b resgate-detached`) para não perder o commit ao trocar de ramo.

## 3. Reset
Com 10 commits na sequência, testei `git reset --soft HEAD~1` (o commit saiu do histórico, mas `10.txt` continuou no Stage com `A`) e depois `git reset --mixed HEAD` (tirou do Stage também, ficando `?? 10.txt` na pasta). O `--hard` apaga tudo inclusive no disco, então não usei aqui sem necessidade.

## 4. Squashing
Para juntar commits pequenos em um só, usei `git reset --soft HEAD~2` seguido de um único `git commit` (também dá para fazer com `git rebase -i HEAD~3` trocando `pick` por `squash`). O histórico passou de 6 para 5 commits mais limpos.

## 5. Basic Revert
Para desfazer o último commit (`48d60db Overwrite greeting.txt`) sem apagar o histórico existente, rodei `git revert --no-edit HEAD`. Ele criou um novo commit (`faf3f4f Revert "Overwrite greeting.txt"`) desfazendo a alteração, que é a forma segura quando o commit já foi enviado para o remoto.

## Referência
- Git Katas: https://github.com/eficode-academy/git-katas
