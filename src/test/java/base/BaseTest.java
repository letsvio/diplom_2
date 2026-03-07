package base;

import config.Config;
import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static io.restassured.RestAssured.given;

public class BaseTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = Config.BASE_URL;
        RestAssured.useRelaxedHTTPSValidation();
        waitForApi();
    }

    String token;

    private static void waitForApi() {
        int attempts = 0;
        int maxAttempts = 10;

        while (attempts < maxAttempts) {
            try {
                given()
                        .get("/ingredients")
                        .then()
                        .statusCode(200);
                return;
            } catch (Exception e) {
                attempts++;
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {}
            }
        }

        throw new RuntimeException("API недоступен после 10 попыток");
    }

    @AfterEach
    public void cleanup() {
        if (token != null) {
            given()
                    .baseUri(Config.BASE_URL)
                    .header("Authorization", token)
                    .delete("/auth/user");
        }
    }
}
