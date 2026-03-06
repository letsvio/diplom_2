package tests;

import config.Config;
import model.User;
import org.junit.jupiter.api.*;
import utils.FakerData;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserCreateTest {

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
    public void createUniqueUser() {
        User user = new User(FakerData.email(), FakerData.password(), FakerData.name());

        token = given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .post("/auth/register")
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .extract().path("accessToken");
    }

    @Test
    public void createExistingUser() {
        User user = new User(FakerData.email(), FakerData.password(), FakerData.name());

        token = given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .post("/auth/register")
                .then()
                .extract().path("accessToken");

        given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .post("/auth/register")
                .then()
                .statusCode(403)
                .body("message", equalTo("User already exists"));
    }

    @Test
    public void createUserWithoutEmail() {
        User user = new User("", FakerData.password(), FakerData.name());

        given()
                .baseUri(Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .post("/auth/register")
                .then()
                .statusCode(403)
                .body("message", equalTo("Email, password and name are required fields"));
    }
}
