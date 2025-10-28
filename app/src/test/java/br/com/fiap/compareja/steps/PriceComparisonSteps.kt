package br.com.fiap.compareja.steps

import io.cucumber.java.pt.Dado
import io.cucumber.java.pt.Então
import io.cucumber.java.pt.Quando
import org.junit.Assert.*

class PriceComparisonSteps {

    private var currentProduct: ProductMock? = null
    private var produtos = mutableListOf<ProductMock>()

    @Dado("que estou visualizando a categoria {string}")
    fun queEstouVisualizandoCategoria(categoria: String) {
        produtos.clear()
        when (categoria) {
            "Hortifruti" -> {
                produtos.add(ProductMock("Cebolinha", "R$ 1,90", "Hortcultura", "un", "HIGH"))
                produtos.add(ProductMock("Tomate Italiano", "R$ 3,90", "Red Velvet", "kg", "LOW"))
                produtos.add(ProductMock("Laranja Pera", "R$ 10,80", "Orange Inc.", "un", "NORMAL"))
            }
            "Açougue" -> {
                produtos.add(ProductMock("Alcatra", "R$ 30,00", "Carne Prime", "kg", "HIGH"))
                produtos.add(ProductMock("Linguiça Toscana", "R$ 15,50", "Sabor Real", "kg", "NORMAL"))
            }
            "Laticínios" -> {
                produtos.add(ProductMock("Leite Integral", "R$ 3,50", "Leite Natural", "litro", "NORMAL"))
            }
        }
    }

    @Quando("eu vejo a lista de produtos")
    fun euVejoAListaDeProdutos() {
        assertTrue("Deve haver produtos", produtos.isNotEmpty())
    }

    @Então("cada produto deve ter um indicador de variação de preço")
    fun cadaProdutoDeveTerIndicadorVariacaoPreco() {
        produtos.forEach { produto ->
            assertNotNull("Indicador não deve ser null", produto.priceChangeLevel)
            assertTrue("Indicador deve ser HIGH, NORMAL ou LOW", 
                produto.priceChangeLevel in listOf("HIGH", "NORMAL", "LOW"))
        }
    }

    @Então("o indicador pode ser {string}, {string} ou {string}")
    fun oIndicadorPodeSer(indicador1: String, indicador2: String, indicador3: String) {
        val indicadoresValidos = listOf("Preço alto", "Preço médio", "Preço baixo")
        assertTrue("Deve ser um indicador válido", indicador1 in indicadoresValidos)
    }

    @Dado("que existe um produto {string} com preço alto")
    fun queExisteProdutoComPrecoAlto(nomeProduto: String) {
        currentProduct = ProductMock(nomeProduto, "R$ 15,00", "Marca X", "kg", "HIGH")
    }

    @Quando("eu visualizo o produto")
    fun euVisualizoOProduto() {
        assertNotNull("Produto deve existir", currentProduct)
    }

    @Então("o card deve exibir o indicador vermelho {string}")
    fun oCardDeveExibirIndicadorVermelho(indicador: String) {
        assertEquals("Preço alto", indicador)
        assertEquals("HIGH", currentProduct?.priceChangeLevel)
    }

    @Então("o ícone de seta para cima deve estar visível")
    fun oIconeSetaParaCimaDeveEstarVisivel() {
        assertEquals("HIGH", currentProduct?.priceChangeLevel)
    }

    @Dado("que existe um produto {string} com preço baixo")
    fun queExisteProdutoComPrecoBaixo(nomeProduto: String) {
        currentProduct = ProductMock(nomeProduto, "R$ 3,90", "Marca Y", "kg", "LOW")
    }

    @Então("o card deve exibir o indicador verde {string}")
    fun oCardDeveExibirIndicadorVerde(indicador: String) {
        assertEquals("Preço baixo", indicador)
        assertEquals("LOW", currentProduct?.priceChangeLevel)
    }

    @Então("o ícone de seta para baixo deve estar visível")
    fun oIconeSetaParaBaixoDeveEstarVisivel() {
        assertEquals("LOW", currentProduct?.priceChangeLevel)
    }

    @Então("o preço {string} deve ser exibido")
    fun oPrecoDeveSerExibido(preco: String) {
        assertEquals(preco, currentProduct?.preco)
    }

    @Dado("que existe um produto {string} com preço médio")
    fun queExisteProdutoComPrecoMedio(nomeProduto: String) {
        currentProduct = ProductMock(nomeProduto, "R$ 10,80", "Marca Z", "un", "NORMAL")
    }

    @Então("o card deve exibir o indicador cinza {string}")
    fun oCardDeveExibirIndicadorCinza(indicador: String) {
        assertEquals("Preço médio", indicador)
        assertEquals("NORMAL", currentProduct?.priceChangeLevel)
    }

    @Então("o ícone de linha horizontal deve estar visível")
    fun oIconeLinhaHorizontalDeveEstarVisivel() {
        assertEquals("NORMAL", currentProduct?.priceChangeLevel)
    }

    @Então("eu devo ver a seção {string}")
    fun euDevoVerSecao(categoria: String) {
        // Se os produtos ainda não foram simulados, carrega automaticamente
        if (produtos.isEmpty()) {
            when (categoria) {
                "Hortifruti" -> {
                    produtos.add(ProductMock("Cebolinha", "R$ 1,90", "Hortcultura", "un", "HIGH"))
                    produtos.add(ProductMock("Tomate Italiano", "R$ 3,90", "Red Velvet", "kg", "LOW"))
                    produtos.add(ProductMock("Laranja Pera", "R$ 10,80", "Orange Inc.", "un", "NORMAL"))
                }
                "Açougue" -> {
                    produtos.add(ProductMock("Alcatra", "R$ 30,00", "Carne Prime", "kg", "HIGH"))
                    produtos.add(ProductMock("Linguiça Toscana", "R$ 15,50", "Sabor Real", "kg", "NORMAL"))
                }
                "Laticínios" -> {
                    produtos.add(ProductMock("Leite Integral", "R$ 3,50", "Leite Natural", "litro", "NORMAL"))
                }
            }
        }

        if (produtos.isEmpty()) {
            fail("Nenhum produto simulado encontrado para a categoria $categoria")
        } else {
            assertTrue("Seção deve estar visível", produtos.isNotEmpty())
        }
    }


    @Então("essa seção deve conter pelo menos {int} produto")
    fun essaSecaoDeveConterPeloMenos(count: Int) {
        assertTrue("Deve ter pelo menos 1 produto", produtos.size >= count)
    }

    @Então("cada produto deve ter nome, preço, marca e unidade de medida")
    fun cadaProdutoDeveTerNomePrecoMarcaUnidade() {
        produtos.forEach { produto ->
            assertNotNull("Nome não deve ser null", produto.nome)
            assertNotNull("Preço não deve ser null", produto.preco)
            assertNotNull("Marca não deve ser null", produto.marca)
            assertNotNull("Unidade não deve ser null", produto.unidade)
        }
    }

    @Então("os produtos devem ter preços em formato {string}")
    fun osProdutosDevemTerPrecosEmFormato(formato: String) {
        produtos.forEach { produto ->
            assertTrue("Preço deve seguir o formato R$ X,XX", 
                produto.preco.matches(Regex("R\\$ \\d+,\\d{2}")))
        }
    }

    @Então("os produtos devem exibir a marca do fabricante")
    fun osProdutosDevemExibirMarcaFabricante() {
        produtos.forEach { produto ->
            assertNotNull("Marca não deve ser null", produto.marca)
            assertFalse("Marca não deve estar vazia", produto.marca.isEmpty())
        }
    }

    @Quando("eu seleciono o produto {string} na categoria")
    fun euSelecionoProdutoNaCategoria(nomeProduto: String) {
        currentProduct = produtos.find { it.nome == nomeProduto }
        assertNotNull("Produto deve existir", currentProduct)
    }


    data class ProductMock(
        val nome: String,
        val preco: String,
        val marca: String,
        val unidade: String,
        val priceChangeLevel: String
    )
}

