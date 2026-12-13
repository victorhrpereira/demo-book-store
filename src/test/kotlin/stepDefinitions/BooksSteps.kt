package stepDefinitions

import constants.BookStore
import io.cucumber.java.pt.Dado
import io.cucumber.java.pt.Entao
import io.cucumber.java.pt.Quando
import io.restassured.RestAssured.given
import io.restassured.http.ContentType
import io.restassured.response.Response
import io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class BooksSteps {
    private var baseUrl = BookStore.BASE_URL
    private lateinit var response: Response

    @Dado("que a Fake REST API está disponível")
    fun configureApi() {
        baseUrl = System.getProperty("api.baseUrl", baseUrl)
    }

    @Quando("solicito a lista de livros")
    fun requestBooks() {
        response = given()
            .baseUri(baseUrl)
            .accept(ContentType.JSON)
            .get("/api/v1/Books")
    }

    @Entao("o status da resposta deve ser {int}")
    fun verifyStatus(expectedStatus: Int) {
        assertEquals(expectedStatus, response.statusCode)
    }

    @Entao("a resposta deve conter livros")
    fun verifyBooksExist() {
        assertEquals("application/json", response.contentType.substringBefore(";"))
        val books = response.jsonPath().getList<Map<String, Any?>>("$")
        assertTrue(books.isNotEmpty(), "A resposta deveria conter ao menos um livro")
    }

    @Entao("todos os livros devem corresponder ao JSON Schema {string}")
    fun verifyBooksMatchSchema(schemaPath: String) {
        response.then()
            .assertThat()
            .body(matchesJsonSchemaInClasspath("schema/$schemaPath"))
    }

    @Entao("a lista deve conter um livro com id {int} e título {string}")
    fun verifyBookExists(id: Int, title: String) {
        val books = response.jsonPath().getList<Map<String, Any?>>("$")
        assertTrue(
            books.any { (it["id"] as? Number)?.toInt() == id && it["title"] == title },
            "A lista deveria conter um livro com id $id e título \"$title\"",
        )
    }
}
