package ge.skillwill.steps;

import ge.skillwill.config.SpecBuilder;
import ge.skillwill.utils.TestData;
import io.qameta.allure.Step;

import static io.restassured.RestAssured.given;

public class AuthSteps {

    @Step("Create auth token")
    public String createToken() {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .body(TestData.createAuthRequest())
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }
}