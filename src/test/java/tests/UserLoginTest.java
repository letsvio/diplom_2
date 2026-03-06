package tests;

import config.Config;
import model.LoginRequest;
import model.User;
import org.junit.jupiter.api.*;
import utils.FakerData;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserLoginTest {

    String token;

    @AfterEach
    public void cleanup() {
        if (token != null) {
            given()
                    .baseUri(Config.BASE_URL)
                    .header("Authorization", token)
                    .delete("/auth/user");
        }
    }

    @Test
    public void loginValidUser() {
        User user = new User(FakerData.email(), FakerData.password(), FakerData.name());

        // create
        given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .post("/auth/register");

        // login
        token = given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(new LoginRequest(user.email, user.password))
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .extract().path("accessToken");
    }

    @Test
    public void loginInvalidUser() {
        given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(new LoginRequest("wrong@test.ru", "123"))
                .post("/auth/login")
                .then()
                .statusCode(401)
                .body("message", equalTo("email or password are incorrect"));
    }
}
