package client;

import io.restassured.response.ValidatableResponse;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserClient {
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String USER_PATH = "/api/auth/user";
    private static final String LOGIN_PATH = "/api/auth/login";

    public ValidatableResponse registerUser(Object user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(REGISTER_PATH)
                .then()
                .log().all()
                .assertThat();
    }
    public ValidatableResponse loginUser(Object user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(LOGIN_PATH)
                .then()
                .log().all()
                .assertThat();
    }

    public ValidatableResponse updateUser(Map<String, String> updateData, String accessToken) {
        return given()
                .header("Content-type", "application/json")
                .header("Authorization", "Bearer " + accessToken)
                .body(updateData)
                .when()
                .patch(USER_PATH)
                .then()
                .log().all()
                .assertThat();
    }

    public ValidatableResponse updateUserWithoutLogin(Map<String, String> updateData) {
        return given()
                .header("Content-type", "application/json")
                .body(updateData)
                .when()
                .patch(USER_PATH)
                .then()
                .log().all()
                .assertThat();
    }

    public ValidatableResponse deleteUser(String email, String accessToken) {
        return given()
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .delete(USER_PATH + "/{email}", email)
                .then()
                .log().all()
                .assertThat();
    }
    }