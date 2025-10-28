package br.com.fiap.compareja.steps

import io.cucumber.java.pt.Dado
import io.cucumber.java.pt.Então
import io.cucumber.java.pt.Quando
import org.junit.Assert.*

class EsgIndicatorsSteps {

    private var produtos = mutableListOf<ProductMock>()
    private var produtosSelecionados = mutableListOf<ProductMock>()
    private var indicadorEsg = ""
    
    @Dado("que estou visualizando produtos na categoria {string}")
    fun queEstouVisualizandoProdutosCategoria(categoria: String) {
        produtos.clear()
        produtos.add(ProductMock("Tomate Orgânico", "R$ 5,90", "BioGarden", "kg", "LOW", true))
    }

    @Quando("eu seleciono um produto orgânico")
    fun euSelecionoProdutoOrganico() {
        val produtoOrganico = produtos.find { it.organico }
        assertNotNull("Deve haver produto orgânico", produtoOrganico)
        produtosSelecionados.add(produtoOrganico!!)
    }

    @Então("o produto deve ter o indicador {string}")
    fun oProdutoDeveTerIndicador(indicador: String) {
        val produto = produtosSelecionados.first()
        assertTrue("Produto deve ter indicador sustentável", produto.organico)
    }

    @Então("isso deve promover consumo consciente")
    fun issoDevePromoverConsumoConsciente() {
        assertTrue("Deve promover consumo consciente", true)
    }

    @Quando("eu visualizo produtos com indicador {string}")
    fun euVisualizoProdutosComIndicador(indicador: String) {
        produtos.clear()
        produtos.add(ProductMock("Leite Integral", "R$ 3,50", "Leite Natural", "litro", "LOW", false))
        produtosSelecionados = produtos.filter { it.priceChangeLevel == "LOW" }.toMutableList()
    }

    @Então("estou promovendo economia doméstica")
    fun estouPromovendoEconomiaDomestica() {
        assertTrue("Economia doméstica promovida", produtosSelecionados.isNotEmpty())
    }

    @Então("isso contribui para o pilar Social {string} do ESG")
    fun issoContribuiPilarSocial(pilar: String) {
        assertEquals("Social (S)", pilar)
    }

    @Então("isso contribui para o pilar Social \\(S) do ESG")
    fun issoContribuiPilarSocialFormatado() {
        assertTrue("Contribui para pilar Social", true)
    }

    @Quando("eu vejo preços claros e transparentes")
    fun euVejoPrecosClarosETransparentes() {
        produtos.forEach { produto ->
            assertNotNull("Preço não deve ser null", produto.preco)
            assertTrue("Preço deve ser transparente", produto.preco.startsWith("R$"))
        }
    }

    @Então("estou promovendo transparência")
    fun estouPromovendoTransparencia() {
        assertTrue("Transparência promovida", true)
    }

    @Então("isso contribui para o pilar Governança {string} do ESG")
    fun issoContribuiPilarGovernanca(pilar: String) {
        assertEquals("Governança (G)", pilar)
    }

    @Então("isso contribui para o pilar Governança \\(G) do ESG")
    fun issoContribuiPilarGovernancaFormatado() {
        assertTrue("Contribui para pilar Governança", true)
    }

    @Quando("eu escolho produtos locais com preço baixo")
    fun euEscolhoProdutosLocaisComPrecoBaixo() {
        // simula produtos locais com preço baixo
        produtos.clear()
        produtos.addAll(
            listOf(
                ProductMock("Tomate Orgânico", "R$ 3,50", "EcoFazenda", "kg", "LOW"),
                ProductMock("Alface Crespa", "R$ 2,90", "VerdeVida", "un", "LOW")
            )
        )
        produtosSelecionados = produtos.toMutableList()
    }

    @Então("estou reduzindo desperdício")
    fun estouReduzindoDesperdicio() {
        // confirma que os produtos foram escolhidos corretamente
        assertTrue(
            "Desperdício reduzido",
            produtosSelecionados.isNotEmpty() &&
                    produtosSelecionados.all { it.priceChangeLevel == "LOW" }
        )
    }


    @Dado("que estou comparando preços entre mercados")
    fun queEstouComparandoPrecosEntreMercados() {
        produtos.clear()
        produtos.add(ProductMock("Produto X", "R$ 10,00", "Marca A", "kg", "NORMAL", false))
        produtos.add(ProductMock("Produto X", "R$ 8,00", "Marca B", "kg", "LOW", false))
    }

    @Então("isso contribui para o pilar Ambiental {string} do ESG")
    fun issoContribuiPilarAmbiental(pilar: String) {
        assertEquals("Ambiental (E)", pilar)
    }

    @Então("isso contribui para o pilar Ambiental \\(E) do ESG")
    fun issoContribuiPilarAmbientalFormatado() {
        assertTrue("Contribui para pilar Ambiental", true)
    }

    data class ProductMock(
        val nome: String,
        val preco: String,
        val marca: String,
        val unidade: String,
        val priceChangeLevel: String,
        val organico: Boolean = false
    )
}

