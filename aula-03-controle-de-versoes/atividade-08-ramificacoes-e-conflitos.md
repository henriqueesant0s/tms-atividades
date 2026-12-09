# Atividade 3.1 - Ramificações, mesclagens e conflitos

## Proposta da atividade

Explorar branches e comparar estratégias de integração, incluindo *fast-forward*, *three-way merge*, resolução manual de conflitos e *rebase*.

## Resolução

### Seis katas de ramificação

| Kata | Procedimento | Resultado esperado no histórico |
|---|---|---|
| Basic Branching | Criar `mybranch`, commitar `file1.txt`, voltar a `master` e commitar `file2.txt` | As referências apontam para commits diferentes; cada workspace mostra os arquivos do branch ativo |
| Fast-forward | Criar `feature/uppercase`, alterar `greeting.txt`, commitar, voltar a `master` e mesclar | `master` avança para o commit da feature, sem commit de merge |
| Three-way merge | Criar `greeting`, alterar greeting; em `master`, criar/commitar README; mesclar `greeting` | Os ramos divergiram e o merge usa o ancestral comum, criando commit que une as linhas |
| Merge conflict | Mesclar `merge-conflict-branch1` em `master`, resolver ambos os trechos e commitar | `git status` lista conflito até o arquivo resolvido ser adicionado |
| Merge mergesort | Mesclar `Mergesort-Impl` em `master` e combinar o código do algoritmo com a versão corrente | O conflito exige preservar a implementação e o restante do arquivo; concluir com add/commit |
| Rebase | Reaplicar `uppercase` sobre `master`, depois mesclar em `master` | A feature recebe novos hashes numa linha linear; a integração final pode avançar sem merge commit |

Comandos típicos para acompanhar cada etapa: `git branch -avv`, `git status -sb`, `git log --oneline --graph --all` e `git diff master..nome-do-ramo`. Os katas do material estão no repositório [eficode-academy/git-katas](https://github.com/eficode-academy/git-katas).

### Cenário de conflito

1. Criar o ramo principal com `README.md` contendo instruções iniciais e registrar o commit.
2. Abrir `dev`, complementar uma seção do README e registrar outra alteração.
3. Voltar ao ramo principal e editar a mesma região do arquivo com uma instrução diferente.
4. Executar `git merge dev`. Como as duas linhas de desenvolvimento alteraram a mesma região, o Git marca o conflito com `<<<<<<<`, `=======` e `>>>>>>>`.
5. Comparar as duas propostas, compor uma versão final que preserve ambas as instruções, remover os marcadores, verificar o arquivo e concluir com `git add README.md` e `git commit`.

### Estratégias de integração

- **Fast-forward:** ocorre quando o ramo de destino não avançou desde a criação do ramo de trabalho; basta mover a referência para o commit mais novo.
- **Three-way merge:** combina os dois históricos a partir de um ancestral comum e cria um commit de merge quando ambos avançaram.
- **Merge com conflito:** não é um tipo diferente de histórico; é uma integração que precisa de decisão humana porque as alterações sobrepõem-se.
- **Rebase:** reaplica os commits de um ramo sobre outra base para produzir uma sequência linear. Como altera identificadores de commits, não se deve reescrever um ramo público compartilhado sem coordenação.

### Comandos de inspeção

```bash
git status
git branch --all
git log --oneline --graph --decorate --all
git diff main...dev
git merge dev
git rebase main
```

Antes e depois de cada integração, `git status` confirma se há conflito ou alteração pendente; o histórico gráfico ajuda a distinguir avanço linear, merge e rebase.

## Conclusão

Branches isolam trabalho, mas integração requer inspeção do histórico e dos arquivos. Em conflitos, a resolução correta depende do significado das mudanças, não de aceitar automaticamente uma das versões.

## Referências

- Git Book: [Branching and Merging](https://git-scm.com/book/en/v2/Git-Branching-Basic-Branching-and-Merging), [Rebasing](https://git-scm.com/book/en/v2/Git-Branching-Rebasing).
