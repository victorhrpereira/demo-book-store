---
name: api-test-implementation
description: Implemente cenários de API mapeados como testes Cucumber em português brasileiro, com steps Kotlin e JSON Schemas reutilizáveis; execute e diagnostique a suíte completa do Gradle.
---

# Implementação e verificação de testes de API

Use esta skill depois de analisar o endpoint e determinar o comportamento esperado.

## Implemente

1. Revise as features, definições de steps, arquivos de schema, runner, `build.gradle.kts` e README existentes. Reutilize os padrões do projeto e não introduza outra stack de testes.
2. Adicione cenários em `src/test/resources/features/` usando Gherkin em português brasileiro (`# language: pt`).
3. Armazene cada schema de resposta em `src/test/resources/schema/<recurso>/<operação>.json`. Prefira o contrato publicado pela API; no relatório final, documente qualquer inferência restante baseada em respostas de exemplo.
4. Marque os cenários com tags que permitam seleção por recurso e operação, por exemplo `@books` e `@get-books`; use tags de intenção como `@smoke` quando aplicável. Evite tags redundantes ou que não representem uma forma útil de seleção.
5. Reutilize, quando viável, steps Cucumber genéricos para validar status, JSON Schema e existência de recursos. A feature deve informar o nome ou caminho do arquivo de schema como parâmetro, em vez de deixá-lo fixo em um step genérico.
6. Valide o status HTTP esperado e o schema da resposta em cada cenário. Quando a solicitação especificar um item, confirme que ele existe em qualquer posição da resposta usando os campos identificadores; valide a posição no array somente quando a ordenação fizer parte do contrato.
7. Mantenha as asserções independentes e informativas. Não flexibilize um schema, uma validação de status ou uma verificação de recurso apenas para fazer o teste passar.

## Verifique e itere

1. Use o Gradle Wrapper no Windows (`.\gradlew.bat clean test`) ou no macOS/Linux (`./gradlew clean test`). Como a suíte chama a API configurada, confirme se a URL efetiva corresponde à solicitação do usuário ou ao valor padrão de `BookStore.BASE_URL`.
2. Após executar a suíte, confirme que o relatório HTML nativo do Cucumber foi gerado em `build/reports/cucumber/cucumber.html`; abra ou inspecione o relatório para verificar os resultados dos cenários e informe esse caminho na resposta final.
3. Use `-PcucumberTags=<expressão>` para selecionar cenários marcados, por exemplo `-PcucumberTags=@books` ou `-PcucumberTags="@books and @smoke"`. Sem essa propriedade, execute toda a suíte. Ao validar uma mudança de comportamento global, não substitua a verificação completa por uma execução filtrada.
4. Se o usuário informar uma URL base pontual, passe-a com `-Papi.baseUrl=<url>` e não a grave nas constantes do projeto nem em configurações versionadas.
5. Examine o cenário que falhou e a saída completa do erro. Determine se a causa é um defeito de implementação, uma expectativa de teste incorreta ou sem suporte, comportamento da API, rede, autenticação ou ambiente.
6. Corrija defeitos do repositório com alterações mínimas e execute novamente a suíte completa. Continue somente enquanto as evidências sustentarem uma correção segura.
7. Se um bloqueio externo ou ambíguo não puder ser corrigido no repositório, pare e informe o cenário exato, o erro observado e a diferença entre fatos confirmados e suposições. Nunca oculte a falha nem declare a suíte aprovada.

## Relatório de conclusão

Resuma os endpoints e cenários implementados, a localização dos schemas e as fontes dos contratos, o comando e o resultado da verificação, o caminho do relatório HTML do Cucumber e qualquer bloqueio restante. Informe quando um schema tiver sido inferido de exemplos, em vez de derivado de um contrato oficial.
