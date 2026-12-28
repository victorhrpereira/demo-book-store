# Relatorio de execucao: Pesquisa de autores - Cenario 1

- **Arquivo de origem:** `src/test/resources/specs/author.md`
- **Data da execucao:** 2026-12-27
- **URL base da API:** `https://fakerestapi.azurewebsites.net`
- **Interface Swagger:** `https://fakerestapi.azurewebsites.net/index.html`
- **Navegador:** Chrome controlado pelo Playwright MCP
- **Escopo:** somente o Cenario 1 - pesquisa de authors
- **Fontes:** especificacao `author.md`; OpenAPI `https://fakerestapi.azurewebsites.net/swagger/v1/swagger.json`; README e constantes do projeto
- **Mapeamento Gherkin:** [test_scenarios/author.md](../test_scenarios/author.md)
- **Evidencias:** /evidence/author

## Resumo

| Resultado | Quantidade |
|---|---:|
| PASSOU | 3 |
| FALHOU | 0 |
| BLOQUEADO | 0 |
| NAO EXECUTADO | 0 |

**Conclusao:** o Cenario 1 passou integralmente nesta execucao.

## Resultados individuais

### 01 - Consultar a lista de autores
**PASSOU**

- **Metodo/endpoint:** `GET /api/v1/Authors`
- **Esperado:** status 200 e lista com `id`, `idBook`, `firstName` e `lastName`.
- **Observado:** status 200 e lista nao vazia contendo os quatro campos.

[JSON](evidence/author/01-get-authors.json) | [Captura do Swagger](evidence/author/01-get-authors.png)

### 02 - Consultar autor existente pelo id
**PASSOU**

- **Metodo/endpoint:** `GET /api/v1/Authors/1`
- **Esperado:** status 200 e o autor com `id`, `idBook`, `firstName` e `lastName`.
- **Observado:** status 200 com `{"id":1,"idBook":1,"firstName":"First Name 1","lastName":"Last Name 1"}`.

[JSON](evidence/author/02-get-author-id-1.json) | [Captura do Swagger](evidence/author/02-get-author-id-1.png)

### 03 - Consultar autor inexistente pelo id
**PASSOU**

- **Metodo/endpoint:** `GET /api/v1/Authors/2147483647`
- **Esperado:** status 404 e mensagem indicando que o autor nao foi encontrado.
- **Observado:** status 404 com a estrutura RFC 7807 contendo `title: "Not Found"` e `status: 404`.

[JSON](evidence/author/03-get-author-not-found.json) | [Captura do Swagger](evidence/author/03-get-author-not-found.png)

## Limites

- Foram executados apenas os cenarios de pesquisa descritos no Cenario 1.
- POST, PUT e DELETE nao foram executados.
- Nenhum dado mutavel foi criado ou alterado.
