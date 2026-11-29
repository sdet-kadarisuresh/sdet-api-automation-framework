package com.sdet.api.tests.auth;

import com.sdet.api.config.ConfigFactory;
import com.sdet.api.models.response.AuthResponse;
import com.sdet.api.tests.base.BaseTest;
import io.qameta.allure.*;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Authentication & Authorization")
@Feature("Token Generation")
public class AuthTests extends BaseTest {

    @Test(description = "Verify successful auth token generation with valid credentials", groups = {"smoke", "auth"})
    @Severity(SeverityLevel.BLOCKER)
    public void testSuccessfulAuthTokenGeneration() {
        Response response = authClient.createTokenResponse(
                ConfigFactory.getConfig().authUsername(),
                ConfigFactory.getConfig().authPassword()
        );

        assertThat(response.getStatusCode())
                .as("Status code must be 200")
                .isEqualTo(200);

        AuthResponse auth = response.as(AuthResponse.class);
        assertThat(auth.getToken())
                .as("Generated auth token should not be null or blank")
                .isNotBlank();
    }

    @Test(description = "Verify failure when providing bad credentials", groups = {"regression", "auth"})
    @Severity(SeverityLevel.CRITICAL)
    public void testAuthFailureWithInvalidCredentials() {
        Response response = authClient.createTokenResponse("invalidUser", "wrongPass");

        assertThat(response.getStatusCode()).isEqualTo(200);
        AuthResponse auth = response.as(AuthResponse.class);

        assertThat(auth.getToken()).isNull();
        assertThat(auth.getReason())
                .as("Reason for failure")
                .isEqualToIgnoringCase("Bad credentials");
    }

    @Test(description = "Verify authentication response conforms to JSON schema", groups = {"regression", "schema"})
    @Severity(SeverityLevel.CRITICAL)
    public void testAuthResponseMatchesJsonSchema() {
        authClient.createTokenResponse(
                ConfigFactory.getConfig().authUsername(),
                ConfigFactory.getConfig().authPassword()
        ).then()
                .assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/auth-response-schema.json"));
    }
}
