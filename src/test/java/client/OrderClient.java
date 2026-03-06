package client;

import io.restassured.response.ValidatableResponse;
import model.OrderRequest;

import static io.restassured.RestAssured.given;

public class OrderClient {

    public ValidatableResponse create(OrderRequest order, String token) {
        return given()
                .header("Authorization", token)
                .header("Content-Type", "application/json")
                .body(order)
                .post("/orders")
                .then();
    }

    public ValidatableResponse createNoAuth(OrderRequest order) {
        return given()
                .header("Content-Type", "application/json")
                .body(order)
                .post("/orders")
                .then();
    }

    public ValidatableResponse getUserOrders(String token) {
        return given()
                .header("Authorization", token)
                .get("/orders")
                .then();
    }
}
