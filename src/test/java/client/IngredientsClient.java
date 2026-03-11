package client;

import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class IngredientsClient {

    public ValidatableResponse getIngredients() {
        return given()
                .get("/ingredients")
                .then();
    }
}
