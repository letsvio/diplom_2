package steps;

import client.IngredientsClient;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

public class IngredientsSteps {

    IngredientsClient client = new IngredientsClient();

    @Step("Получить список ингредиентов")
    public ValidatableResponse getIngredients() {
        return client.getIngredients();
    }
}
