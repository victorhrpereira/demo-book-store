CRUD de autores (authors)

1- Pesquisa de authors:
* deve ser possível pesquisar por todos os authors ou por um author específico através do seu ID.
* Na response deve ser retornado o status code 200 e a lista de authors ou o author específico contendo os seguintes campos:
  * id do author (id)
  * id do book (bookId)
  * primeiro nome (firstName)
  * último nome (lastName)
  * data de cadastro (createdAt)
  * data de atualização (updatedAt)
* Se o author não for encontrado, deve ser retornado o status code 404 e uma mensagem de erro informando que o author não foi encontrado.

2- Criação de authors:
* deve ser possível criar um novo author através de uma requisição POST.
* Na requisição deve ser enviado um JSON contendo os seguintes campos:
  * id do book (bookId)
  * primeiro nome (firstName)
  * último nome (lastName)
* Na response deve ser retornado o status code 201 e o author criado contendo os seguintes campos:
  * id do author (id)
  * id do book (bookId)
  * primeiro nome (firstName)
  * último nome (lastName)
  * data de cadastro (createdAt)

3- Atualização de authors:
* deve ser possível atualizar um author existente através de uma requisição PUT.
* Na requisição deve ser enviado um JSON contendo os seguintes campos:
  * id do book (bookId)
  * primeiro nome (firstName)
  * último nome (lastName)
* Na response deve ser retornado o status code 200 e o author atualizado contendo os mesmos campos passados na requisição.
  
4- Exclusão de authors:
* deve ser possível excluir um author existente através de uma requisição DELETE informando o ID do author.
* Na response deve ser retornado o status code 204 e uma mensagem de sucesso informando que o author foi excluído com sucesso.
* Se o author não for encontrado, deve ser retornado o status code 404 e uma mensagem de erro informando que o author não foi encontrado.
