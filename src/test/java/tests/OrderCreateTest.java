package tests;

import config.Config;
import model.*;
import org.junit.jupiter.api.*;
import utils.FakerData;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class OrderCreateTest {

    String token;
    List<String> ingredients;

    @BeforeEach
    public void setup() {
        ingredients = given()
                .baseUri(Config.BASE_URL)
                .get("/ingredients")
                .then()
                .statusCode(200)
                .extract().path("data._id");

        User user = new User(FakerData.email(), FakerData.password(), FakerData.name());

        given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .post("/auth/register");

        token = given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(new LoginRequest(user.email, user.password))
                .post("/auth/login")
                .then()
                .extract().path("accessToken");
    }

    @AfterEach
    public void cleanup() {
        given()
                .baseUri(Config.BASE_URL)
                .header("Authorization", token)
                .delete("/auth/user");
    }

    @Test
    public void createOrderWithAuth() {
        given()
                .baseUri(Config.BASE_URL)
                .header("Authorization", token)
                .header("Content-Type", "application/json")
                .body(new OrderRequest(List.of(ingredients.get(0))))
                .post("/orders")
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void createOrderWithoutAuth() {
        given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(new OrderRequest(List.of(ingredients.get(0))))
                .post("/orders")
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void createOrderWithoutIngredients() {
        given()
                .baseUri(Config.BASE_URL)
                .header("Authorization", token)
                .header("Content-Type", "application/json")
                .body(new OrderRequest(List.of()))
                .post("/orders")
                .then()
                .statusCode(400)
                .body("message", containsString("must be provided"));
    }

    @Test
    public void createOrderInvalidHash() {
        given()
                .baseUri(Config.BASE_URL)
                .header("Authorization", token)
                .header("Content-Type", "application/json")
                .body(new OrderRequest(List.of("invalid_hash")))
                .post("/orders")
                .then()
                .statusCode(400); // ← правильный статус
    }

}
