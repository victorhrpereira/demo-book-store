package stepDefinitions

import constants.BookStore
import io.cucumber.java.After
import io.cucumber.java.pt.Dado
import io.cucumber.java.pt.Entao
import io.cucumber.java.pt.Quando
import io.restassured.RestAssured.given
import io.restassured.http.ContentType
import io.restassured.response.Response
import io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import java.time.Instant

class BooksSteps {
    private var baseUrl = BookStore.BASE_URL
    private lateinit var response: Response
    private var createdBookId: Int? = null
    private var deleteAttempted = false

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

    @Quando("solicito o livro com id {int}")
    fun requestBook(id: Int) {
        response = given()
            .baseUri(baseUrl)
            .accept(ContentType.JSON)
            .get("/api/v1/Books/$id")
    }

    @Quando("crio um livro temporário para teste")
    fun createTemporaryBook() {
        val id = (2_000_000_000L + System.nanoTime().rem(147_483_647L)).toInt()
        createdBookId = id
        response = given()
            .baseUri(baseUrl)
            .contentType("application/json; v=1.0; charset=UTF-8")
            .accept(ContentType.JSON)
            .body(bookPayload(id, "Livro temporário de teste"))
            .post("/api/v1/Books")
    }

    @Quando("atualizo o livro temporário para o título {string}")
    fun updateTemporaryBook(title: String) {
        val id = requireNotNull(createdBookId) { "O livro temporário ainda não foi criado" }
        response = given()
            .baseUri(baseUrl)
            .contentType("application/json; v=1.0; charset=UTF-8")
            .accept(ContentType.JSON)
            .body(bookPayload(id, title))
            .put("/api/v1/Books/$id")
    }

    @Quando("excluo o livro temporário")
    fun deleteTemporaryBook() {
        val id = requireNotNull(createdBookId) { "O livro temporário ainda não foi criado" }
        deleteAttempted = true
        response = given()
            .baseUri(baseUrl)
            .delete("/api/v1/Books/$id")
        if (response.statusCode == 200) {
            createdBookId = null
        }
    }

    @Entao("o status da resposta deve ser {int}")
    fun verifyStatus(expectedStatus: Int) {
        assertEquals(
            expectedStatus,
            response.statusCode,
            "Corpo da resposta: ${response.body.asString()}",
        )
    }

    @Entao("a resposta deve conter livros")
    fun verifyBooksExist() {
        assertEquals("application/json", response.contentType.substringBefore(";"))
        val books = response.jsonPath().getList<Map<String, Any?>>("$")
        assertTrue(books.isNotEmpty(), "A resposta deveria conter ao menos um livro")
    }

    @Entao("a resposta deve representar o livro com id {int} e título {string}")
    fun verifyBookResponse(id: Int, title: String) {
        assertEquals(id, response.jsonPath().getInt("id"))
        assertEquals(title, response.jsonPath().getString("title"))
    }

    @Entao("a resposta deve representar o livro temporário com título {string}")
    fun verifyTemporaryBookResponse(title: String) {
        val id = requireNotNull(createdBookId) { "O id do livro temporário não está disponível" }
        verifyBookResponse(id, title)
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

    @Entao("o corpo da resposta deve estar vazio")
    fun verifyEmptyResponseBody() {
        assertTrue(response.body.asString().isEmpty(), "A resposta DELETE deveria estar sem corpo")
    }

    @After
    fun cleanUpTemporaryBook() {
        val id = createdBookId ?: return
        if (deleteAttempted) return

        val cleanupResponse = given()
            .baseUri(baseUrl)
            .delete("/api/v1/Books/$id")
        assertEquals(200, cleanupResponse.statusCode, "Não foi possível limpar o livro temporário")
    }

    private fun bookPayload(id: Int, title: String) = mapOf(
        "id" to id,
        "title" to title,
        "description" to "Livro temporário criado pelo teste automatizado",
        "pageCount" to 100,
        "excerpt" to "Registro temporário",
        "publishDate" to Instant.now().toString(),
    )
}
