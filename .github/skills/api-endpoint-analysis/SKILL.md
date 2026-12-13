---
name: api-endpoint-analysis
description: Consulte a documentação da API e os endpoints solicitados, identifique os contratos de resposta e mapeie cenários de teste sustentados por evidências antes da implementação.
---

# Análise de endpoints de API

Use esta skill antes de escrever testes para um endpoint novo ou quando seu comportamento não estiver claro.

## Identifique o alvo

1. Leia `src/test/kotlin/constants/BookStore.kt` e use `BookStore.BASE_URL`, a menos que o usuário informe explicitamente outra URL base na solicitação atual.
2. Identifique, com base na solicitação do usuário, o caminho, método HTTP, parâmetros, cabeçalhos, corpo da requisição e casos de sucesso ou erro exatos. Não amplie o escopo solicitado.
3. Consulte primeiro a documentação do repositório e as especificações da API, incluindo documentos OpenAPI/Swagger quando disponíveis. Use a documentação oficial do endpoint como fonte principal para os status esperados e os schemas de resposta.

## Inspecione com segurança

- Para investigação, use somente a documentação e chamadas não mutáveis (`GET`, `HEAD`, `OPTIONS`).
- Faça chamadas `POST`, `PUT`, `PATCH` ou `DELETE` somente se o usuário tiver solicitado explicitamente o método e o endpoint. Respeite esse escopo e considere se a chamada pode criar, alterar ou remover dados persistentes.
- Não investigue rotas não relacionadas, não enumere dados sensíveis, não contorne autenticação e não grave segredos na saída de comandos ou em arquivos do repositório.
- Se um endpoint exigir credenciais que não estejam configuradas, informe essa dependência; não invente credenciais.

## Mapeie cenários e evidências

Para cada cenário solicitado, determine:

- Método e endpoint.
- Pré-condições, parâmetros e corpo da requisição, se aplicáveis.
- Status esperado e respectiva fonte documental ou evidência.
- Schema da resposta e fonte do contrato (prefira OpenAPI ou documentação oficial).
- Se o cenário exige verificar um recurso ou identificador específico e quais campos o identificam.
- Casos de erro relevantes que tenham sido solicitados explicitamente ou documentados.

Crie um mapa conciso dos cenários antes da implementação. Não invente comportamentos esperados quando não houver documentação. Se não for possível determinar com segurança o status esperado, o schema ou os dados de teste, peça ao usuário o contrato que falta ou informe claramente a limitação das evidências antes de prosseguir.

Se houver apenas uma resposta da API disponível, trate-a como uma amostra observada, não como o contrato completo. Considere campos opcionais, valores nulos, formatos e variações somente quando houver evidências para isso. Evite ajustar excessivamente o schema a um único objeto de resposta.
