# Atividade 2.1 - Fundamentos do Git e versionamento

## Proposta da atividade

Praticar a criação de repositórios, registro de alterações e consulta do histórico; compreender o uso de `.gitignore`, comandos de recuperação, tags e versionamento semântico.

## Resolução

### Esquema de versões

Para uma aplicação pública, adotaria `MAJOR.MINOR.PATCH`: uma mudança incompatível aumenta `MAJOR`; uma funcionalidade compatível aumenta `MINOR`; uma correção compatível aumenta `PATCH`. Assim, `1.0.0` é a primeira versão estável, `1.1.0` adiciona uma funcionalidade e `1.1.3` representa a terceira correção dessa linha. Se depois houver uma nova funcionalidade, a sequência passa a `1.2.0`; uma quebra de API pode iniciar `2.0.0`. Pré-lançamentos podem ser identificados, por exemplo, como `2.0.0-rc.1`.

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

Um `.gitignore` com `*.tmp`, `build/` e `doc/*.pdf` ignora arquivos temporários com essa extensão, saídas de compilação e PDFs diretamente dentro de `doc`. O padrão não remove do Git arquivos que já estejam rastreados. Para desfazer mudanças, escolheria o comando de acordo com o estado: `git restore --staged arquivo` tira do *staging* sem apagar a edição local; `git restore arquivo` descarta a edição local; `git revert <commit>` cria um novo commit que desfaz outro sem reescrever o histórico compartilhado. `git commit --amend` é apropriado apenas antes de compartilhar o commit que será substituído.

### Tags

Tags nomeiam pontos importantes do histórico, em geral versões publicadas. `git tag v1.0.0` cria uma tag leve; `git tag -a v1.0.0 -m "Versão 1.0.0"` cria uma tag anotada com mensagem e metadados. `git tag --list 'v1.1.*'` filtra nomes; `git show v1.0.0` inspeciona a referência. Para enviar uma tag: `git push origin v1.0.0`.

## Conclusão

Commits pequenos e mensagens claras facilitam revisão e recuperação. O versionamento semântico comunica o impacto de uma mudança, enquanto tags ligam um nome legível ao commit publicado.

## Referências

- Git: [Getting Started](https://git-scm.com/book/en/v2/Getting-Started-About-Version-Control), [gitignore](https://git-scm.com/docs/gitignore), [git-tag](https://git-scm.com/docs/git-tag), [git-revert](https://git-scm.com/docs/git-revert).
- [Semantic Versioning 2.0.0](https://semver.org/).
