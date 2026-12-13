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

O cenário, escrito em português brasileiro com palavras-chave Gherkin do dialeto português (`pt`), chama `GET https://fakerestapi.azurewebsites.net/api/v1/Books` e verifica o status HTTP, o tipo de conteúdo, a presença de livros, a conformidade de todos os itens com o JSON Schema em `src/test/resources/schema/books/get-books.json` e os dados do livro esperado.

Para usar outra URL base:

```powershell
.\gradlew.bat test -Papi.baseUrl=https://example.com
```

## Agente de QA de API

O perfil `.github/agents/api-qa.agent.md` define o agente **QA de API** para analisar endpoints, mapear cenários, implementar automações e executar a suíte até passar ou encontrar um bloqueio externo/ambíguo. As skills reutilizáveis ficam em `.github/skills/`: `api-endpoint-analysis` para investigação e mapeamento, e `api-test-implementation` para implementação, diagnóstico e verificação. As instruções do agente e das skills estão em português brasileiro (pt-BR).

No GitHub Copilot, selecione **QA de API** no seletor de agentes e solicite o método e endpoint que deseja automatizar. O agente usa `BookStore.BASE_URL` como padrão; para uma URL alternativa, informe-a explicitamente no pedido. Chamadas de escrita ou exclusão só são feitas quando o método e endpoint correspondentes forem explicitamente solicitados.

## Estrutura

- `src/test/resources/features/books.feature`: cenário BDD.
- `src/test/resources/schema/books/get-books.json`: contrato JSON esperado para a lista de livros.
- `src/test/kotlin/constants/BookStore.kt`: constantes compartilhadas, incluindo a URL base padrão da API.
- `src/test/kotlin/stepDefinitions/BooksSteps.kt`: definições dos steps Cucumber e chamadas Rest Assured.
- `src/test/java/runner/RunCucumberTest.java`: suíte JUnit Platform que aciona o engine Cucumber para executar as features.
