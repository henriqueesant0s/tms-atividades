# Atividade 4.1 - Repositórios remotos e colaboração

## Proposta da atividade

Criar e clonar um remoto, sincronizar alterações, comparar referências locais e remotas e colaborar em branches compartilhados.

## Resolução

### Fluxo remoto

```bash
git clone https://github.com/usuario/meu-remoto.git
git remote -v
git status -sb
git pull --ff-only origin main
git add README.md
git commit -m "Atualiza orientações do repositório"
git push origin main
```

`origin` é o nome usual do remoto criado pelo clone. `fetch` atualiza as referências remotas sem integrar arquivos; `pull` busca e integra; `push` envia commits locais. Antes de enviar, verifico `git status -sb` e `git log --oneline --graph --all` para perceber se os ramos divergiram.

O fluxo do primeiro exercício é: criar `meu_remoto` no GitHub com README inicial; clonar; usar `git remote -v` e `git status`; depois alterar o README pela interface web, executar `git fetch origin` e `git diff HEAD..origin/main` para visualizar a alteração remota; `git pull --ff-only origin main` a integra. Acrescentar a instrução Pro Git, commitar localmente e comparar `git log --left-right --oneline main...origin/main` mostra o commit local ainda não enviado.

### Colaboração por branch

Para reduzir interferência no ramo principal, cada participante cria um ramo de tarefa, registra commits pequenos e publica o ramo para revisão:

```bash
git switch -c dev1
# editar e revisar os arquivos
git add README.md
git commit -m "Documenta primeira tarefa"
git push -u origin dev1
```

Depois de receber alterações de outra pessoa, `git fetch origin` atualiza as referências; `git log origin/main..HEAD` lista commits locais ainda não enviados e `git diff HEAD..origin/main` ajuda a comparar conteúdos. A integração pode ser feita por *pull request* após revisão. Se a equipe optar por `pull`, é importante identificar conflitos, resolvê-los e confirmar o estado antes de novo envio.

Nos exercícios em duas cópias locais, a segunda cópia pode ser representada por um clone do mesmo GitHub remoto. Cada cópia registra uma alteração em README, envia por `push` e a outra atualiza com `pull`. Para o branch remoto, publico `dev1` com `git push -u origin dev1`; a opção `-u` configura o upstream e permite usar `git pull`/`git push` sem repetir o nome remoto. Em `fixes`, faço commit separado e integro a atualização recebida, comparando os três estados (clone A, remoto e clone B).

### Práticas complementares dos slides

- **Stash:** `git stash push -m "trabalho em andamento"`; o diretório fica limpo para corrigir o bug; depois `git stash apply --index` restaura mudanças staged e unstaged; `git stash drop` remove a entrada já recuperada.
- **Detached HEAD:** `git switch --detach <sha-do-commit-A>` permite inspecionar um commit antigo. Para preservá-lo em branch, executar `git switch -c the-beginning`; a referência passa a acompanhar esse commit.
- **Reset:** `git reset --soft HEAD~1` move HEAD e mantém mudanças staged; `--mixed` (padrão) também limpa o índice; `--hard` reescreve índice e diretório de trabalho e descarta alterações, portanto usar somente em cópia descartável. `git revert <sha>` cria um commit compensatório e mantém o histórico.
- **Squashing:** `git rebase -i HEAD~5`, marcar os commits posteriores como `squash`/`fixup`, escrever uma mensagem única; corrigir o arquivo e `git commit --amend` se o commit ainda for local. Depois de publicados, não reescrever sem coordenação.
- **Basic revert:** reverter o último commit e depois um commit que introduziu um arquivo sensível remove seus efeitos do estado atual, mas o commit original e o arquivo continuam acessíveis no histórico. Para segredos reais, também é necessário revogar a credencial e seguir o procedimento de remoção do host; `revert` não apaga informação histórica.

### Cuidados

- Não incluir senhas, tokens ou arquivos gerados no repositório.
- Usar mensagens de commit que descrevam a mudança.
- Preferir branches de tarefa e revisar diferenças antes de integrar.
- Não usar `push --force` em branch compartilhado sem acordo explícito.

## Conclusão

O remoto guarda referências que permitem compartilhar commits, mas a sincronização exige distinguir buscar, integrar e publicar. Revisar o histórico e o diff antes do push reduz sobrescritas acidentais.

## Referências

- Git Book: [Working with Remotes](https://git-scm.com/book/en/v2/Git-Basics-Working-with-Remotes).
- GitHub Docs: [About remote repositories](https://docs.github.com/en/get-started/getting-started-with-git/about-remote-repositories).
