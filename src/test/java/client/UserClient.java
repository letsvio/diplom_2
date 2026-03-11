package client;

import io.restassured.response.ValidatableResponse;
import model.LoginRequest;
import model.User;

import static io.restassured.RestAssured.given;

public class UserClient {

    public ValidatableResponse create(User user) {
        return given()
                .header("Content-Type", "application/json")
                .body(user)
                .post("/auth/register")
                .then();
    }

    public ValidatableResponse login(LoginRequest login) {
        return given()
                .header("Content-Type", "application/json")
                .body(login)
                .post("/auth/login")
                .then();
    }

    public ValidatableResponse update(User user, String token) {
        return given()
                .header("Authorization", token)
                .header("Content-Type", "application/json")
                .body(user)
                .patch("/auth/user")
                .then();
    }

    public ValidatableResponse delete(String token) {
        return given()
                .header("Authorization", token)
                .delete("/auth/user")
                .then();
    }
}
