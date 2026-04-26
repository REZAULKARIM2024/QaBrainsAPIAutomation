package api.endpoints;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class UserAPI {

    public static Response createUser(String body) {
        return given()
                .header("Content-Type", "application/json")
                .body(body)
        .when()
                .post("/posts")
        .then()
                .extract().response();
    }

    public static Response getUser() {
        return given()
        .when()
                .get("/posts/1")
        .then()
                .extract().response();
    }

    public static Response updateUser(String body) {
        return given()
                .header("Content-Type", "application/json")
                .body(body)
        .when()
                .put("/posts/1")
        .then()
                .extract().response();
    }

    public static Response deleteUser() {
        return given()
        .when()
                .delete("/posts/1")
        .then()
                .extract().response();
    }

    public static Response invalidEndpoint() {
        return given()
        .when()
                .get("/invalid-endpoint")
        .then()
                .extract().response();
    }
}