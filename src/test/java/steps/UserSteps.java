package steps;

import client.UserClient;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import model.LoginRequest;
import model.User;

public class UserSteps {

    UserClient client = new UserClient();

    @Step("Создать пользователя")
    public ValidatableResponse create(User user) {
        return client.create(user);
    }

    @Step("Авторизовать пользователя")
    public ValidatableResponse login(LoginRequest login) {
        return client.login(login);
    }

    @Step("Обновить данные пользователя")
    public ValidatableResponse update(User user, String token) {
        return client.update(user, token);
    }

    @Step("Удалить пользователя")
    public ValidatableResponse delete(String token) {
        if (token == null || token.isEmpty()) {
            return null; // или просто не вызывать delete
        }
        return client.delete(token);
    }
}
