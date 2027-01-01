# Instruções para agentes de IA

## Commits e Git Flow

- Use branches `feature/<nome>`, `bugfix/<nome>` e `hotfix/<nome>` conforme o tipo de mudança.
- Escreva mensagens de commit em português do Brasil e siga Conventional Commits, por exemplo: `feat: adiciona autenticação de usuários`.
- Inclua o trailer de coautoria acordado para commits feitos com assistência de IA:
  `Co-authored-by: OpenAI Codex <codex@openai.com>`.
- Faça push somente quando o usuário solicitar explicitamente.
- Inclua no commit apenas os arquivos relacionados ao escopo pedido pelo usuário.
