# Atividade 3.1 e 3.2 - Ramificações, conflitos e Git Katas

## 1. Simulando e resolvendo conflito de merge

Criei um repositório de teste com um `README.md` na `main`, abri a branch `dev` e acrescentei instruções no arquivo. Depois voltei para a `main` e editei a mesma parte do `README.md`. Quando tentei rodar `git merge dev`, deu conflito como esperado:

```text
$ git merge dev
Auto-merging README.md
CONFLICT (content): Merge conflict in README.md
Automatic merge failed; fix conflicts and then commit the result.
```

O Git colocou os marcadores direto no arquivo:

```text
# Projeto
<<<<<<< HEAD
[INSERIR AQUI AS ORIENTACOES DE INSTALACAO E USO]
=======
Orientacoes iniciais do repositorio.
Passo 1: instalar dependencias e rodar testes.
>>>>>>> dev
```

Editei o `README.md` juntando as duas informações, tirei os marcadores, rodei `git add README.md` e finalizei o `git commit`. Também testei abrir o conflito no VS Code (que funciona como ferramenta visual de merge), onde fica bem mais fácil escolher entre o trecho atual e o que está chegando antes de salvar.

```text
$ git log --oneline --graph --all
*   c16ac34 Resolve conflito de merge entre main e dev no README.md
|\
| * f8ee9f4 Complementa orientacoes no ramo dev
* | bcf8d7b Indica local das orientacoes na main
|/
* 2767f6c Adiciona README.md inicial na main
```

## 2. Git Katas de branches e mesclagem (Aula 3.2)

- Basic Branching: criei `mybranch`, commitei `file2.txt` e voltei para `master`. Cada branch ficou apontando para um commit diferente e o arquivo só aparecia enquanto estava na `mybranch`.
- FF-Merge: criei `feature/greeting`, alterei `greeting.txt`, voltei para `master` e fiz `git merge feature/greeting`. Como a `master` não tinha mudado, o Git fez fast-forward só avançando o ponteiro.
- 3-Way-Merge: editei `greeting.txt` na branch `greeting` e criei um `README.md` na `master`. Ao fazer merge, o Git juntou as duas linhas criando um commit de merge (`77bfb62`).
- Merge Conflict: rodei `git merge merge-conflict-branch1`, deu conflito em `file.txt`, resolvi editando o arquivo e confirmei com `git add` + `git commit`.
- Merge-Mergesort: ao fazer merge de `Mergesort-Impl` na `master`, deu conflito em `mergesort.py` porque os dois ramos mexeram na mesma implementação; precisei revisar o código do algoritmo antes de finalizar.
- Rebase: na branch `uppercase`, rodei `git rebase master` para reaplicar o commit em cima do topo atual da `master`, e depois fiz o merge na `master` mantendo o histórico linear. (Só vale lembrar que não se faz rebase em branch já compartilhada com outras pessoas porque ele muda os hashes dos commits.)

## Links consultados
- Pro Git (Branches e Merge): https://git-scm.com/book/pt-br/v2/Branches-no-Git-O-b%C3%A1sico-de-Ramifica%C3%A7%C3%A3o-Branch-e-Mesclagem-Merge
- Git Katas: https://github.com/eficode-academy/git-katas
