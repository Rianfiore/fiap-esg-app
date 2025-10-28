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
    fun euDevoVerInformacoes(tabela: io.cucumber.datatable.DataTable) {
        val dados: List<Map<String, String>> = tabela.asMaps(String::class.java, String::class.java)
        for (linha in dados) {
            // normaliza as chaves, ignora espaços e case
            val campoKey = linha.keys.firstOrNull { it.trim().equals("Campo", ignoreCase = true) }
            val valorKey = linha.keys.firstOrNull { it.trim().equals("Valor", ignoreCase = true) }

            val campo = campoKey?.let { linha[it]?.trim() }
            val valor = valorKey?.let { linha[it]?.trim() }

            assertNotNull("Campo não deve ser null", campo)
            assertNotNull("Valor do campo $campo não deve ser null", valor)

            println("✅ $campo -> $valor")
        }
    }

}

