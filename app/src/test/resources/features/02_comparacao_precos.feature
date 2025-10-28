#language: pt
Funcionalidade: Comparação de preços entre mercados
  Como um consumidor ESG consciente
  Eu quero comparar preços de produtos entre diferentes mercados
  Para tomar decisões sustentáveis e econômicas

  Cenário: Visualizar indicadores de variação de preço
    Dado que estou visualizando a categoria "Hortifruti"
    Quando eu vejo a lista de produtos
    Então cada produto deve ter um indicador de variação de preço
    E o indicador pode ser "Preço alto", "Preço médio" ou "Preço baixo"

  Cenário: Produto com preço alto
    Dado que existe um produto "Cebolinha" com preço alto
    Quando eu visualizo o produto
    Então o card deve exibir o indicador vermelho "Preço alto"
    E o ícone de seta para cima deve estar visível

  Cenário: Produto com preço baixo
    Dado que existe um produto "Tomate Italiano" com preço baixo
    Quando eu visualizo o produto
    Então o card deve exibir o indicador verde "Preço baixo"
    E o ícone de seta para baixo deve estar visível
    E o preço "R$ 3,90" deve ser exibido

  Cenário: Produto com preço médio
    Dado que existe um produto "Laranja Pera" com preço médio
    Quando eu visualizo o produto
    Então o card deve exibir o indicador cinza "Preço médio"
    E o ícone de linha horizontal deve estar visível

