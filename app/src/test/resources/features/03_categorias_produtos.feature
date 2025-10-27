#language: pt
Funcionalidade: Navegação por categorias de produtos
  Como um usuário do CompareJa
  Eu quero navegar entre diferentes categorias de produtos
  Para encontrar produtos sustentáveis e econômicos

  Cenário: Visualizar categoria Hortifruti
    Dado que estou na tela principal
    Quando eu rolo a página para baixo
    Então eu devo ver a seção "Hortifruti"
    E essa seção deve conter pelo menos 1 produto
    E cada produto deve ter nome, preço, marca e unidade de medida

  Cenário: Visualizar categoria Açougue
    Dado que estou na tela principal
    Quando eu rolo a página para baixo
    Então eu devo ver a seção "Açougue"
    E essa seção deve conter pelo menos 1 produto
    E os produtos devem ter preços em formato "R$ X,XX"

  Cenário: Visualizar categoria Laticínios
    Dado que estou na tela principal
    Quando eu rolo a página para baixo
    Então eu devo ver a seção "Laticínios"
    E essa seção deve conter pelo menos 1 produto
    E os produtos devem exibir a marca do fabricante

  Cenário: Informações completas do produto
    Dado que estou visualizando a categoria "Hortifruti"
    Quando eu seleciono o produto "Tomate Italiano"
    Então eu devo ver as seguintes informações:
      | Campo      | Valor           |
      | Nome       | Tomate Italiano |
      | Preço      | R$ 3,90         |
      | Marca      | Red Velvet      |
      | Unidade    | kg              |
      | Indicador  | Preço baixo     |

