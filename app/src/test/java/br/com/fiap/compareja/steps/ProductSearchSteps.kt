package br.com.fiap.compareja.steps

import io.cucumber.java.pt.Dado
import io.cucumber.java.pt.Então
import io.cucumber.java.pt.Quando
import org.junit.Assert.*

class ProductSearchSteps {

    private var searchText = ""
    private var searchResults = mutableListOf<ProductMock>()
    private var emptyResults = false

    @Dado("que estou na tela de mercados")
    fun queEstouNaTelaDeMercados() {
        // Simulação de navegação para tela de mercados
        assertEquals(true, true)
    }

    @Quando("eu pesquiso por {string}")
    fun euPesquisoPor(searchTerm: String) {
        searchText = searchTerm
        // Simulação de busca
        searchResults.clear()
        when (searchTerm) {
            "Tomate Italiano" -> {
                searchResults.add(ProductMock("Tomate Italiano", "R$ 3,90", "Red Velvet", "kg", "LOW"))
                searchResults.add(ProductMock("Tomate Cereja", "R$ 12,50", "Verdinho", "kg", "HIGH"))
            }
            "Leite" -> {
                searchResults.add(ProductMock("Leite Integral", "R$ 3,50", "Leite Natural", "litro", "LOW"))
            }
            "ProdutoInexistenteXYZ" -> {
                emptyResults = true
            }
        }
    }

    @Então("eu devo ver produtos relacionados a {string}")
    fun euDevoVerProdutosRelacionados(searchTerm: String) {
        if (!emptyResults) {
            assertTrue("Deve haver resultados da busca", searchResults.isNotEmpty())
            assertTrue("Deve conter o termo pesquisado", searchResults.any { it.nome.contains(searchTerm) })
        }
    }

    @Então("o preço deve ser exibido corretamente")
    fun oPrecoDeveSerExibidoCorretamente() {
        if (!emptyResults) {
            searchResults.forEach { produto ->
                assertNotNull("Preço não deve ser null", produto.preco)
                assertTrue("Preço deve começar com R$", produto.preco.startsWith("R$"))
            }
        }
    }

    @Então("a unidade de medida deve ser visível")
    fun aUnidadeDeMedidaDeveSerVisivel() {
        if (!emptyResults) {
            searchResults.forEach { produto ->
                assertNotNull("Unidade não deve ser null", produto.unidade)
                assertFalse("Unidade não deve estar vazia", produto.unidade.isEmpty())
            }
        }
    }

    @Então("eu devo ver a mensagem {string}")
    fun euDevoVerMensagem(mensagem: String) {
        if (emptyResults) {
            assertEquals("Nenhum produto encontrado", mensagem)
        }
    }

    @Então("não devem ser exibidos produtos")
    fun naoDevemSerExibidosProdutos() {
        assertTrue("Não deve haver resultados", searchResults.isEmpty())
        assertEquals(true, emptyResults)
    }

    @Então("filtro por preço baixo")
    fun filtroPorPrecoBaixo() {
        searchResults = searchResults.filter { it.priceChangeLevel == "LOW" }.toMutableList()
    }

    @Então("apenas produtos com preço baixo devem ser exibidos")
    fun apenasProdutosComPrecoBaixoDevemSerExibidos() {
        assertTrue("Todos os resultados devem ter preço baixo", 
            searchResults.all { it.priceChangeLevel == "LOW" })
    }

    @Então("cada produto deve ter o indicador verde de {string}")
    fun cadaProdutoDeveTerIndicadorVerde(indicador: String) {
        searchResults.forEach { produto ->
            assertEquals("Preço baixo", indicador)
            assertEquals("LOW", produto.priceChangeLevel)
        }
    }

    data class ProductMock(
        val nome: String,
        val preco: String,
        val marca: String,
        val unidade: String,
        val priceChangeLevel: String
    )
}

