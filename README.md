# API test automation

Projeto de automação de testes de API com Java 25, Kotlin, Rest Assured e Cucumber.

## Requisitos

- JDK 25. O Gradle Wrapper usa o Foojay Toolchains Resolver para baixar o JDK 25 automaticamente se ele não estiver instalado.
- Acesso à internet para baixar dependências e executar o cenário contra a Fake REST API.

## Executar os testes

No Windows:

```powershell
.\gradlew.bat test
```

O Cucumber gera o relatório HTML em `build/reports/cucumber/cucumber.html`. Execute os testes novamente para atualizar o relatório.

Os cenários podem ser selecionados pelas tags Cucumber. O cenário de consulta de livros está marcado com `@books`, `@get-books` e `@smoke`. Para executar cenários que tenham uma tag específica, passe `cucumberTags` ao Gradle:

```powershell
.\gradlew.bat test '-PcucumberTags=@smoke'
```

```bash
./gradlew test -PcucumberTags=@get-books
```

Também é possível combinar tags usando a expressão do Cucumber, por exemplo `@books and @smoke`:

```powershell
.\gradlew.bat test '-PcucumberTags=@books and @smoke'
```

Sem `cucumberTags`, o Gradle executa todos os cenários.

Em macOS/Linux:

```bash
./gradlew test
```

Os cenários, escritos em português brasileiro com palavras-chave Gherkin do dialeto português (`pt`), cobrem `GET /api/v1/Books`, `GET /api/v1/Books/{id}` e o fluxo `POST /api/v1/Books` → `PUT /api/v1/Books/{id}` → `DELETE /api/v1/Books/{id}`. Validam os status HTTP e os schemas em `src/test/resources/schema/books/`. O fluxo CRUD cria um livro temporário com id dinâmico e o exclui ao final; se uma etapa anterior falhar, um hook tenta limpar o registro. O DELETE observado retorna corpo vazio, portanto o cenário valida a ausência de corpo em vez de aplicar JSON Schema a uma resposta que não contém JSON.

O OpenAPI oficial declara o modelo `Book` e os schemas das respostas GET, mas não descreve o corpo de resposta de POST, PUT ou DELETE. Os testes observaram POST e PUT retornando um objeto `Book` e DELETE retornando corpo vazio. Assim, as validações de schema das respostas POST/PUT refletem o comportamento observado, não um contrato oficial publicado.

Para usar outra URL base:

```powershell
.\gradlew.bat test -Papi.baseUrl=https://example.com
```

## Agente de QA de API

O perfil `.github/agents/api-qa.agent.md` define o agente **QA de API** para analisar endpoints, mapear cenários, implementar automações e executar a suíte até passar ou encontrar um bloqueio externo/ambíguo. As skills reutilizáveis ficam em `.github/skills/`: `api-endpoint-analysis` para investigação e mapeamento, e `api-test-implementation` para implementação, diagnóstico e verificação. As instruções do agente e das skills estão em português brasileiro (pt-BR).

No GitHub Copilot, selecione **QA de API** no seletor de agentes e solicite o método e endpoint que deseja automatizar. O agente usa `BookStore.BASE_URL` como padrão; para uma URL alternativa, informe-a explicitamente no pedido. Chamadas de escrita ou exclusão só são feitas quando o método e endpoint correspondentes forem explicitamente solicitados.

## Agente exploratório de QA

O perfil `.github/agents/qa-explorer.agent.md` define o agente **qa-explorer-agent** para analisar uma especificação Markdown em `src/test/resources/specs/`, mapear cenários Gherkin em `src/test/resources/specs/test_scenarios/` e executar validações manuais na API configurada no projeto ou em uma URL informada no pedido. A interface Swagger deve ser aberta em `<origem-da-api>/index.html` (por exemplo, `https://fakerestapi.azurewebsites.net/index.html`); `/swagger/v1/swagger.json` é o documento OpenAPI, não a interface. Para operar o Swagger e capturar evidências, o agente usa o Playwright MCP com Chrome visível (`--browser chrome`); cada imagem é uma captura do viewport da página Swagger com a resposta da operação, não da área de trabalho inteira do Windows. O agente mantém somente os artefatos da execução mais recente, diretamente em `reports/<spec>.md`, `reports/<spec>.pdf` e `reports/evidence/<spec>/<cenário>.png`, sem pastas de data/hora. Cada cenário Gherkin completo aparece junto ao resultado individual correspondente; os status PASSOU/FALHOU são rotulados, coloridos e em negrito. O Markdown e o PDF incluem os horários de início e fim em horário de Brasília (UTC-03:00), e o PDF preserva a estrutura do Markdown. Antes de concluir, o agente audita os dois arquivos contra o mapeamento, verifica estilos e conteúdo do PDF e confirma que fechou o navegador Playwright.

No GitHub Copilot, selecione **qa-explorer-agent** e informe o nome do arquivo `.md` a validar; também é possível informar uma URL base alternativa.

## Estrutura

- `src/test/resources/features/books.feature`: cenários BDD para listagem, consulta por id e fluxo CRUD.
- `src/test/resources/schema/books/get-books.json`: schema da coleção de livros conforme o modelo OpenAPI.
- `src/test/resources/schema/books/book.json`: schema de um livro; oficial para GET e baseado em resposta observada para POST/PUT.
- `src/test/kotlin/constants/BookStore.kt`: constantes compartilhadas, incluindo a URL base padrão da API.
- `src/test/kotlin/stepDefinitions/BooksSteps.kt`: definições dos steps Cucumber e chamadas Rest Assured.
- `src/test/java/runner/RunCucumberTest.java`: suíte JUnit Platform que aciona o engine Cucumber para executar as features.
