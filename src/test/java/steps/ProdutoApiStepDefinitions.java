package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProdutoApiStepDefinitions {

    private Response response;

    @Given("que configuro a URL base da API")
    public void queConfiguroAUrlBaseDaApi() {
        RestAssured.baseURI = "https://dummyjson.com";
    }

    @When("envio uma requisicao POST para adicionar um novo produto")
    public void envioUmaRequisicaoPostParaAdicionarUmNovoProduto() {
        Map<String, Object> produtoPayload = new HashMap<>();
        produtoPayload.put("title", "Hyaluronic Acid Serum");
        produtoPayload.put("price", 19);
        produtoPayload.put("discountPercentage", 13.31);
        produtoPayload.put("stock", 110);
        produtoPayload.put("rating", 4.83);
        produtoPayload.put("brand", "L'Oreal Paris");
        produtoPayload.put("category", "skincare");

        response = given()
                .header("Content-Type", "application/json")
                .body(produtoPayload)
                .when()
                .post("/products/add");
    }

    @Then("o status code da resposta deve ser {int}")
    public void oStatusCodeDaRespostaDeveSer(int statusCodeEsperado) {
        System.out.println("\n========== RETORNO DA API ==========");
        response.prettyPrint();
        System.out.println("====================================\n");

        response.then().statusCode(statusCodeEsperado);
    }

    @And("valido que os campos obrigatorios {string} e {string} estao presentes")
    public void validoQueOsCamposObrigatoriosEEstaoPresentes(String campo1, String campo2) {
        response.then()
                .body(campo1, notNullValue())
                .body(campo2, notNullValue());

        Assertions.assertNotNull(response.jsonPath().get(campo1), "O campo " + campo1 + " é obrigatório e veio nulo.");
        Assertions.assertNotNull(response.jsonPath().get(campo2), "O campo " + campo2 + " é obrigatório e veio nulo.");
    }

    @When("envio uma requisicao GET para consultar o produto de ID {int}")
    public void envioUmaRequisicaoGetParaConsultarOProdutoDeId(int idProduto) {
        response = given()
                .when()
                .get("/products/" + idProduto);
    }

    @And("verifico se o campo title do json esta como esperado")
    public void verificoSeOCampoTitleDoJsonEstaComoEsperado() {
        String titleEsperado = "Essence Mascara Lash Princess";
        String titleRetornado = response.jsonPath().getString("title");
        Assertions.assertEquals(titleEsperado, titleRetornado, "O título do produto não corresponde ao esperado.");
    }
}