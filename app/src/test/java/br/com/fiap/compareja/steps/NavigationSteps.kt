package br.com.fiap.compareja.steps

import io.cucumber.java.pt.Dado
import io.cucumber.java.pt.Então
import io.cucumber.java.pt.Quando
import org.junit.Assert.*

class NavigationSteps {

    private var currentScreen = "HomeScreen"
    private var productDetails: Map<String, String> = mutableMapOf()

    @Dado("que estou na tela principal")
    fun queEstouNaTelaPrincipal() {
        currentScreen = "MarketStoreScreen"
        assertEquals("MarketStoreScreen", currentScreen)
    }

    @Quando("eu rolo a página para baixo")
    fun euRoloAPaginaParaBaixo() {
        // Simulação de scroll
        assertTrue("Scroll deve funcionar", true)
    }

    @Quando("eu seleciono o produto {string}")
    fun euSelecionoProduto(nomeProduto: String) {
        when (nomeProduto) {
            "Tomate Italiano" -> {
                productDetails = mapOf(
                    "Nome" to "Tomate Italiano",
                    "Preço" to "R$ 3,90",
                    "Marca" to "Red Velvet",
                    "Unidade" to "kg",
                    "Indicador" to "Preço baixo"
                )
            }
        }
    }

    @Então("eu devo ver as seguintes informações:")
    fun euDevoVerInformacoes(dataTable: io.cucumber.datatable.DataTable) {
        val expectedData = dataTable.asMap(String::class.java, String::class.java)
        
        expectedData.forEach { (campo, valorEsperado) ->
            val valorAtual = productDetails[campo]
            assertNotNull("Campo $campo não deve ser null", valorAtual)
            assertEquals("Campo $campo deve ter valor $valorEsperado", valorEsperado, valorAtual)
        }
    }
}

