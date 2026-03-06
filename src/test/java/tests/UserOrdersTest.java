package tests;

import config.Config;
import model.*;
import org.junit.jupiter.api.*;
import utils.FakerData;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserOrdersTest {

    String token;

    @BeforeEach
    public void setup() {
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
    public void getOrdersWithAuth() {
        given()
                .baseUri(Config.BASE_URL)
                .header("Authorization", token)
                .get("/orders")
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void getOrdersWithoutAuth() {
        given()
                .baseUri(Config.BASE_URL)
                .get("/orders")
                .then()
                .statusCode(401)
                .body("message", equalTo("You should be authorised"));
    }
}
