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
