# Atividade 2.2 - Git Katas de operações básicas

## Proposta da atividade

Praticar commits, staging, tags, regras de ignore, alteração do último commit e limpeza de arquivos locais.

## Resolução reproduzível

Os comandos abaixo devem ser executados em uma cópia descartável por kata. Eles registram o procedimento e o resultado esperado; este roteiro não prova, por si só, que cada etapa foi executada pelo estudante.

### 1. Basic Commits

```bash
mkdir basic-commits && cd basic-commits
git init
echo "primeira versão" > arquivo.txt
git add arquivo.txt
git commit -m "Adiciona arquivo inicial"
echo "segunda versão" >> arquivo.txt
git add arquivo.txt
git commit -m "Atualiza arquivo"
git log --oneline -2
```

Resultado: dois commits aparecem no histórico e `git status -sb` fica limpo.

### 2. Basic Staging

```bash
echo "linha A" > a.txt
echo "linha B" > b.txt
git add a.txt
git status --short
git diff -- b.txt
git diff --staged -- a.txt
```

Resultado: `a.txt` aparece staged; `b.txt` permanece fora do índice. O diff staged exibe a linha A.

### 3. Tags

```bash
git tag v1.0.0
git tag -a v1.1.0 -m "Versão 1.1.0"
git tag --list
git show --no-patch v1.1.0
```

Resultado: as duas referências aparecem; `v1.1.0` inclui anotação e metadados.

### 4. Ignore

```bash
echo "*.tmp" > .gitignore
echo "temporário" > rascunho.tmp
git status --short --ignored
```

Resultado: `rascunho.tmp` é ignorado. Se o arquivo já estiver rastreado, a regra não o remove do índice; `git rm --cached rascunho.tmp` deixa de rastreá-lo sem apagá-lo localmente.

### 5. Amend

```bash
echo "texto" > nota.txt
git add nota.txt
git commit -m "Adiciona nota"
echo "complemento" >> nota.txt
git add nota.txt
git commit --amend --no-edit
git log --oneline -1
```

Resultado: o commit mais recente é substituído por um novo hash contendo o complemento. Não usar amend para reescrever um commit já compartilhado sem coordenação.

### 6. Basic Cleaning

```bash
echo "rascunho" > descartavel.tmp
git clean -n
git clean -f
git status --short
```

Resultado: a simulação (`-n`) lista o arquivo antes de removê-lo; depois da confirmação, o status não mostra arquivos não rastreados. `git clean -f` é destrutivo e só deve ser usado após revisar a lista, em diretório descartável.

## Conclusão

Os seis katas exercitam estados diferentes do repositório. Conferir `git status`, `git diff` e `git log` antes de cada operação ajuda a entender exatamente o que será incluído, alterado ou apagado.

## Referências

- [Eficode Academy - Git Katas](https://github.com/eficode-academy/git-katas).
- [Git - documentação oficial](https://git-scm.com/docs).
