# Atividade 4.2 - Git Katas de recuperação e histórico

## Proposta da atividade

Praticar stash, detached HEAD, reset, squash de commits e reversão com `git revert`.

## Resolução reproduzível

Use uma cópia descartável e crie commits de exemplo antes de cada kata. Os comandos registram o procedimento e o estado esperado; não substituem evidência de execução individual.

### 1. Basic Stashing

```bash
git status -sb
git stash push -m "trabalho em andamento"
git status -sb
git stash list
git stash apply --index
git stash drop
```

O stash guarda alterações staged e unstaged, limpa o diretório de trabalho e depois pode reaplicá-las. Conferir conflitos antes de remover a entrada.

### 2. Detached HEAD

```bash
git switch --detach <hash-do-commit>
git log --oneline -1
git switch -c investigacao
```

No estado detached, HEAD aponta diretamente para um commit. Criar um branch antes de continuar alterações preserva commits novos sob uma referência nomeada.

### 3. Reset

```bash
git reset --soft HEAD~1
git status --short
git reset --mixed HEAD~1
git status --short
```

`--soft` move o ponteiro e mantém mudanças staged; `--mixed` também limpa o índice, deixando as mudanças no diretório. `--hard` descarta alterações do índice e do diretório, por isso deve ser usado apenas após revisar e confirmar que o clone é descartável.

### 4. Squashing

```bash
git rebase -i HEAD~3
```

Manter o primeiro commit como `pick` e marcar os seguintes como `squash` ou `fixup`; revisar a mensagem final e conferir o histórico com `git log --oneline --graph`. Reescrever histórico público requer coordenação com quem já o clonou.

### 5. Basic Revert

```bash
git revert HEAD
git log --oneline -2
git status -sb
```

O `revert` cria um novo commit que desfaz o efeito de outro e preserva a sequência histórica. Ele não apaga o conteúdo do commit antigo; se um segredo foi publicado, revogar a credencial e seguir o procedimento do host.

## Conclusão

Stash, reset e revert têm efeitos diferentes sobre mudanças e histórico. Inspecionar `status`, `log` e diffs antes e depois de cada comando ajuda a escolher a operação correta.

## Referências

- [Git - git-stash](https://git-scm.com/docs/git-stash).
- [Git - git-switch](https://git-scm.com/docs/git-switch).
- [Git - git-reset](https://git-scm.com/docs/git-reset).
- [Git - git-rebase](https://git-scm.com/docs/git-rebase).
- [Git - git-revert](https://git-scm.com/docs/git-revert).
