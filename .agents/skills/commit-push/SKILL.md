---
name: commit-push
description: Crie commits e envie alterações do projeto quando o usuário solicitar; siga as convenções de AGENTS.md e mantenha mudanças fora do escopo fora do commit.
---

# Commit e push

Use esta skill quando o usuário pedir para criar um commit, fazer push ou ambos neste repositório.

## Fonte das regras

Leia o `AGENTS.md` na raiz do repositório antes de preparar um commit. Siga as regras de nomenclatura de branches, Conventional Commits, pt-BR, coautoria e autorização para push. Se esta skill e o `AGENTS.md` divergirem, siga o `AGENTS.md`.

## Fluxo de trabalho

1. Antes de preparar arquivos, confira a branch atual, a árvore de trabalho e o diff. Identifique os arquivos exatos dentro do escopo pedido pelo usuário.
2. Não inclua alterações staged ou unstaged que não façam parte do escopo. Adicione apenas os arquivos solicitados; nunca adicione `.env`, credenciais, arquivos gerados ou trabalho sem relação com o pedido.
3. Escreva uma mensagem Conventional Commit concisa, em pt-BR, que descreva a alteração real. Inclua o trailer de coautoria exigido pelo `AGENTS.md` para commits feitos com assistência de IA.
4. Crie o commit somente quando o usuário pedir. Se ele pedir apenas o commit, encerre sem fazer push.
5. Faça push somente quando o usuário pedir explicitamente. Envie a branch atual para o upstream configurado ou use o remoto e a branch apropriados quando não houver upstream.
6. Informe o hash e a mensagem do commit, a branch, o resultado do push e qualquer alteração que ainda não esteja commitada.

## Limites

- Não faça amend, rebase, reset, force-push nem descarte alterações do usuário, a menos que ele peça explicitamente essa operação.
- Se não houver alterações dentro do escopo, não crie um commit vazio; informe isso ao usuário.
- Se o commit ou push falhar, preserve a árvore de trabalho e informe a falha. Não tente novamente com opções destrutivas do Git.
