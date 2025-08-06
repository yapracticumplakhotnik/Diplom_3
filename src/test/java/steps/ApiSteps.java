package steps;

import config.TestData;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class ApiSteps {
    public static String createUser(String email, String password, String name) {
        String jsonBody = String.format(
                "{\"email\": \"%s\", \"password\": \"%s\", \"name\": \"%s\"}",
                email, password, name
        );

        Response response = given()
                .header("Content-type", "application/json")
                .and()
                .body(jsonBody)
                .when()
                .post(TestData.API_URL + "/register");

        return response.then().extract().path("accessToken");
    }

    public static void deleteUser(String token) {
        given()
                .header("Authorization", token)
                .when()
                .delete(TestData.API_URL + "/user")
                .then()
                .statusCode(202);
    }

    public static String loginUser(String email, String password) {
        String jsonBody = String.format(
                "{\"email\": \"%s\", \"password\": \"%s\"}",
                email, password
        );

        Response response = given()
                .header("Content-type", "application/json")
                .and()
                .body(jsonBody)
                .when()
                .post(TestData.API_URL + "/login");

        return response.then().extract().path("accessToken");
    }
}
