# language: pt

Funcionalidade: API de livros

  @books @get-books @smoke
  Cenário: Consultar a lista de livros
    Dado que a Fake REST API está disponível
    Quando solicito a lista de livros
    Então o status da resposta deve ser 200
    E a resposta deve conter livros
    E todos os livros devem corresponder ao JSON Schema "books/get-books.json"
    E a lista deve conter um livro com id 2 e título "Book 2"

  @books @get-book @smoke
  Cenário: Consultar um livro pelo id
    Dado que a Fake REST API está disponível
    Quando solicito o livro com id 2
    Então o status da resposta deve ser 200
    E todos os livros devem corresponder ao JSON Schema "books/book.json"
    E a resposta deve representar o livro com id 2 e título "Book 2"

  @books @post-books @put-books @delete-books @crud
  Cenário: Criar, atualizar e excluir um livro
    Dado que a Fake REST API está disponível
    Quando crio um livro temporário para teste
    Então o status da resposta deve ser 200
    E todos os livros devem corresponder ao JSON Schema "books/book.json"
    E a resposta deve representar o livro temporário com título "Livro temporário de teste"
    Quando atualizo o livro temporário para o título "Livro temporário atualizado"
    Então o status da resposta deve ser 200
    E todos os livros devem corresponder ao JSON Schema "books/book.json"
    E a resposta deve representar o livro temporário com título "Livro temporário atualizado"
    Quando excluo o livro temporário
    Então o status da resposta deve ser 200
    E o corpo da resposta deve estar vazio
