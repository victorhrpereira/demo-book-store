# language: pt

Funcionalidade: CRUD de autores

  Cenário: Consultar a lista de autores
    Dado que a API está disponível em "https://fakerestapi.azurewebsites.net"
    Quando envio GET para "/api/v1/Authors"
    Então o status da resposta deve ser 200
    E o corpo deve ser uma lista de autores
    E cada autor deve conter "id", "idBook", "firstName" e "lastName"

  Cenário: Consultar um autor existente pelo id
    Dado que existe pelo menos um autor
    Quando envio GET para "/api/v1/Authors/{id}"
    Então o status da resposta deve ser 200
    E o corpo deve representar o autor consultado
    E o autor deve conter "id", "idBook", "firstName" e "lastName"

  Cenário: Consultar um autor inexistente pelo id
    Dado que o id 2147483647 não identifica um autor
    Quando envio GET para "/api/v1/Authors/2147483647"
    Então o status da resposta deve ser 404
    E o corpo deve informar que o autor não foi encontrado

  Cenário: Criar um autor temporário
    Dado que a API está disponível
    E que o livro com idBook 1 existe ou é aceito pela API
    Quando envio POST para "/api/v1/Authors" com idBook 1 e nomes temporários identificáveis
    Então o status da resposta deve ser 201
    E o corpo deve conter "id", "idBook", "firstName", "lastName" e "createdAt"
    E o autor criado deve corresponder aos dados enviados

  Cenário: Atualizar o autor temporário
    Dado que existe um autor temporário criado pelo cenário anterior
    Quando envio PUT para "/api/v1/Authors/{id}" com idBook 1 e nomes temporários atualizados
    Então o status da resposta deve ser 200
    E o corpo deve conter "id", "idBook", "firstName" e "lastName"
    E o autor deve corresponder aos dados enviados

  Cenário: Excluir o autor temporário
    Dado que existe um autor temporário criado pelo fluxo
    Quando envio DELETE para "/api/v1/Authors/{id}"
    Então o status da resposta deve ser 204
    E o corpo não deve conter dados
    E o retorno deve informar que o autor foi excluído com sucesso

  Cenário: Excluir um autor inexistente
    Dado que o id 2147483647 não identifica um autor
    Quando envio DELETE para "/api/v1/Authors/2147483647"
    Então o status da resposta deve ser 404
    E o corpo deve informar que o autor não foi encontrado
