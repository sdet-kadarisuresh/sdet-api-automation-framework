package com.sdet.api.clients;

import com.sdet.api.constants.Endpoints;
import com.sdet.api.models.request.AuthRequest;
import com.sdet.api.models.response.AuthResponse;
import com.sdet.api.specs.SpecBuilder;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthClient {

    @Step("Authenticate user and retrieve session token for: {username}")
    public Response createTokenResponse(String username, String password) {
        AuthRequest payload = new AuthRequest(username, password);

        return given()
                .spec(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .post(Endpoints.AUTH);
    }

    public String getToken(String username, String password) {
        AuthResponse authResponse = createTokenResponse(username, password)
                .then()
                .spec(SpecBuilder.getResponseSpec(200))
                .extract()
                .as(AuthResponse.class);

        return authResponse.getToken();
    }
}
