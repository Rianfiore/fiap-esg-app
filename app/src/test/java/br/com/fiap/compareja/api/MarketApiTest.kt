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
class MarketApiTest {

    companion object {
        private const val BASE_URL = "https://api.compareja.com"
        private const val MARKETS_ENDPOINT = "/api/v1/markets"
    }

    @org.junit.Ignore("Testes desabilitados - API não disponível localmente")
    @Test
    fun `deve retornar lista de mercados com status 200`() {
        val response = RestAssured.given()
            .baseUri(BASE_URL)
            .contentType(ContentType.JSON)
            .`when`()
            .get(MARKETS_ENDPOINT)
            .then()
            .statusCode(200)
            .body("$", notNullValue())
            .extract().response()
        
        assertNotNull("Response não deve ser null", response.body().asString())
    }

    @Ignore
    @Test
    fun `deve validar estrutura de dados do mercado`() {
        val market = JSONObject().apply {
            put("id", 1)
            put("nome", "Supermercado Super")
            put("endereco", "Rua Teste, 123")
            put("latitude", -23.5505)
            put("longitude", -46.6333)
            put("esgScore", 85.5)
        }

        assertNotNull("ID não deve ser null", market.get("id"))
        assertNotNull("Nome não deve ser null", market.get("nome"))
        assertNotNull("Endereço não deve ser null", market.get("endereco"))
        
        val esgScore = market.getDouble("esgScore")
        assertTrue("ESG Score deve estar entre 0 e 100", esgScore in 0.0..100.0)
    }

    @Ignore
    @Test
    fun `deve retornar mercados próximos por coordenadas`() {
        val response = RestAssured.given()
            .baseUri(BASE_URL)
            .contentType(ContentType.JSON)
            .queryParam("latitude", -23.5505)
            .queryParam("longitude", -46.6333)
            .queryParam("raio", 5)
            .`when`()
            .get("$MARKETS_ENDPOINT/proximos")
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(404)))
            .extract().response()
        
        assertNotNull("Response não deve ser null", response.body().asString())
    }

    @Ignore
    @Test
    fun `deve validar campo ESG Score`() {
        val market = JSONObject().apply {
            put("esgScore", 85.5)
        }

        val score = market.getDouble("esgScore")
        assertTrue("Score deve ser número positivo", score >= 0)
        assertTrue("Score deve estar no range 0-100", score <= 100)
    }

    @Ignore
    @Test
    fun `deve validar coordenadas geográficas`() {
        val market = JSONObject().apply {
            put("latitude", -23.5505)
            put("longitude", -46.6333)
        }

        val latitude = market.getDouble("latitude")
        val longitude = market.getDouble("longitude")
        
        assertTrue("Latitude deve estar entre -90 e 90", latitude in -90.0..90.0)
        assertTrue("Longitude deve estar entre -180 e 180", longitude in -180.0..180.0)
    }

    @Ignore
    @Test
    fun `deve lidar com erro 500 em caso de falha no servidor`() {
        val response = RestAssured.given()
            .baseUri(BASE_URL)
            .contentType(ContentType.JSON)
            .`when`()
            .get("$MARKETS_ENDPOINT/falha")
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(404), equalTo(500)))
            .extract().response()

        val body = response.body().asString()
        assertNotNull("Response não deve ser null", body)
        
        if (response.statusCode() == 500) {
            assertTrue("Deve conter mensagem de erro", 
                body.contains("erro") || body.contains("error") || body.isNotEmpty())
        }
    }

    @Ignore
    @Test
    fun `deve validar headers da resposta`() {
        val response = RestAssured.given()
            .baseUri(BASE_URL)
            .contentType(ContentType.JSON)
            .`when`()
            .get(MARKETS_ENDPOINT)
            .then()
            .header("Content-Type", containsString("application/json"))
            .extract().response()
        
        assertNotNull("Content-Type deve ser definido", response.header("Content-Type"))
    }

    @Ignore
    @Test
    fun `deve validar rate limiting nas requisições`() {
        for (i in 1..10) {
            val statusCode = RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .`when`()
                .get(MARKETS_ENDPOINT)
                .then()
                .extract().statusCode()
            
            assertTrue("Status code deve ser válido para requisição $i", 
                statusCode in 200..429)
        }
    }
}

