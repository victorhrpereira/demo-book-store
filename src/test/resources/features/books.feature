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
