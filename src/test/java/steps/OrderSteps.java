package steps;

import client.OrderClient;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import model.OrderRequest;

public class OrderSteps {

    OrderClient client = new OrderClient();

    @Step("Создать заказ")
    public ValidatableResponse create(OrderRequest order, String token) {
        return client.create(order, token);
    }

    @Step("Создать заказ без авторизации")
    public ValidatableResponse createNoAuth(OrderRequest order) {
        return client.createNoAuth(order);
    }

    @Step("Получить заказы пользователя")
    public ValidatableResponse getUserOrders(String token) {
        return client.getUserOrders(token);
    }
}
