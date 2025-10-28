#language: pt
Funcionalidade: Integração com API de produtos
  Como o sistema CompareJa
  Eu quero integrar com uma API de produtos
  Para fornecer dados atualizados e precisos aos usuários

  Cenário: API retorna lista de produtos com sucesso
    Dado que a API de produtos está disponível
    Quando eu solicito a lista de produtos da categoria "Hortifruti"
    Então a API deve retornar status code 200
    E o corpo da resposta deve ser um JSON válido
    E deve conter pelo menos 1 produto
    E cada produto deve ter os campos: id, nome, preco, marca, unidade, categoria

  Cenário: API valida estrutura do JSON de produto
    Dado que a API de produtos está disponível
    Quando eu solicito os detalhes de um produto específico
    Então a API deve retornar status code 200
    E o JSON deve seguir o schema definido
    E deve conter o campo "nome" como string
    E deve conter o campo "preco" como number
    E deve conter o campo "categoria" como string

  Cenário: API retorna erro 404 para produto inexistente
    Dado que a API de produtos está disponível
    Quando eu solicito um produto com ID inexistente
    Então a API deve retornar status code 404
    E a mensagem de erro deve ser informativa

  Cenário: API retorna erro 500 em caso de falha no servidor
    Dado que a API de produtos está indisponível
    Quando eu solicito a lista de produtos
    Então a API deve retornar status code 500
    E o corpo da resposta deve conter uma mensagem de erro

