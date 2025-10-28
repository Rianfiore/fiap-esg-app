package br.com.fiap.compareja.api

import io.restassured.RestAssured
import io.restassured.http.ContentType
import org.hamcrest.Matchers.*
import org.junit.Test
import org.junit.Ignore
import org.junit.Assert.*
import org.json.JSONObject

// Testes de API desabilitados - requerem API real
// Configure uma API mock antes de habilitar estes testes
class ProductApiTest {

    companion object {
        private const val BASE_URL = "https://api.compareja.com"
        private const val PRODUCTS_ENDPOINT = "/api/v1/products"
    }

    @org.junit.Ignore("Testes desabilitados - API não disponível localmente")
    @Test
    fun `deve retornar lista de produtos com status 200`() {
        val response = RestAssured.given()
            .baseUri(BASE_URL)
            .contentType(ContentType.JSON)
            .`when`()
            .get("$PRODUCTS_ENDPOINT/category/Hortifruti")
            .then()
            .statusCode(200)
            .extract().response()

        val jsonPath = response.jsonPath()
        assertNotNull("Response deve conter dados", response.body().asString())
        
        // Valida que a resposta contém uma lista de produtos
        if (jsonPath.get<List<Any>>("produtos") != null) {
            assertTrue("Deve conter produtos", jsonPath.getList<Any>("produtos").isNotEmpty())
        }
    }

    @Ignore
    @Test
    fun `deve validar estrutura do JSON de produto`() {
        val productJson = JSONObject().apply {
            put("id", 1)
            put("nome", "Tomate Italiano")
            put("preco", 3.90)
            put("marca", "Red Velvet")
            put("unidade", "kg")
            put("categoria", "Hortifruti")
        }

        assertEquals("Nome deve ser string", "Tomate Italiano", productJson.getString("nome"))
        assertTrue("Preço deve ser number", productJson.get("preco") is Number)
        assertEquals("Categoria deve ser string", "Hortifruti", productJson.getString("categoria"))
    }

    @Ignore
    @Test
    fun `deve retornar 404 para produto inexistente`() {
        val response = RestAssured.given()
            .baseUri(BASE_URL)
            .contentType(ContentType.JSON)
            .`when`()
            .get("$PRODUCTS_ENDPOINT/99999")
            .then()
            .statusCode(404)
            .extract().response()

        val errorMessage = response.body().asString()
        assertTrue("Mensagem de erro deve conter informação", 
            errorMessage.contains("erro") || errorMessage.contains("not found"))
    }

    @Ignore
    @Test
    fun `deve validar schema JSON para lista de produtos`() {
        // Este teste valida se a estrutura do JSON segue um schema definido
        val sampleProduct = mapOf(
            "id" to 1,
            "nome" to "Produto Teste",
            "preco" to 10.50,
            "marca" to "Marca Teste",
            "unidade" to "kg",
            "categoria" to "Teste"
        )

        // Validar estrutura obrigatória
        assertTrue("JSON deve conter id", sampleProduct.containsKey("id"))
        assertTrue("JSON deve conter nome", sampleProduct.containsKey("nome"))
        assertTrue("JSON deve conter preco", sampleProduct.containsKey("preco"))
        assertTrue("JSON deve conter marca", sampleProduct.containsKey("marca"))
        assertTrue("JSON deve conter unidade", sampleProduct.containsKey("unidade"))
        assertTrue("JSON deve conter categoria", sampleProduct.containsKey("categoria"))
    }

    @Ignore
    @Test
    fun `deve validar tipos de dados do JSON`() {
        val product = JSONObject().apply {
            put("id", 1)
            put("nome", "Tomate")
            put("preco", 3.90)
            put("marca", "Red Velvet")
            put("unidade", "kg")
            put("categoria", "Hortifruti")
        }

        assertTrue("ID deve ser inteiro", product.get("id") is Int)
        assertTrue("Nome deve ser string", product.get("nome") is String)
        assertTrue("Preco deve ser number", product.get("preco") is Number)
        assertTrue("Marca deve ser string", product.get("marca") is String)
        assertTrue("Unidade deve ser string", product.get("unidade") is String)
        assertTrue("Categoria deve ser string", product.get("categoria") is String)
    }

    @Ignore
    @Test
    fun `deve retornar produtos filtrados por categoria`() {
        val categories = listOf("Hortifruti", "Açougue", "Laticínios")
        
        categories.forEach { category ->
            val response = RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .queryParam("categoria", category)
                .`when`()
                .get(PRODUCTS_ENDPOINT)
                .then()
                .statusCode(both(greaterThanOrEqualTo(200)).and(lessThan(300)))
                .extract().response()
            
            assertNotNull("Response não deve ser null para categoria $category", response.body().asString())
        }
    }

    @Ignore
    @Test
    fun `deve validar formato de preço no JSON`() {
        val product = JSONObject().apply {
            put("preco", 3.90)
        }

        val preco = product.getDouble("preco")
        assertTrue("Preço deve ser positivo", preco > 0)
        assertTrue("Preço deve ter no máximo 2 casas decimais", 
            preco.toString().split(".")[1].length <= 2)
    }
}

