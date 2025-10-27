#language: pt
Funcionalidade: Busca de produtos
  Como um consumidor consciente
  Eu quero buscar produtos por palavra-chave
  Para encontrar o melhor preço e tomar decisões sustentáveis

  Cenário: Busca bem-sucedida de produto
    Dado que estou na tela de mercados
    Quando eu pesquiso por "Tomate Italiano"
    Então eu devo ver produtos relacionados a "Tomate Italiano"
    E o preço deve ser exibido corretamente
    E a unidade de medida deve ser visível

  Cenário: Busca sem resultados
    Dado que estou na tela de mercados
    Quando eu pesquiso por "ProdutoInexistenteXYZ"
    Então eu devo ver a mensagem "Nenhum produto encontrado"
    E não devem ser exibidos produtos

  Cenário: Busca com filtro de preço baixo
    Dado que estou na tela de mercados
    Quando eu pesquiso por "Leite"
    E filtro por preço baixo
    Então apenas produtos com preço baixo devem ser exibidos
    E cada produto deve ter o indicador verde de "Preço baixo"

