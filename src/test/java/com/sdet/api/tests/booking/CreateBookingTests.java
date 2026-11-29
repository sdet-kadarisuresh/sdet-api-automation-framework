package com.sdet.api.tests.booking;

import com.sdet.api.models.request.BookingRequest;
import com.sdet.api.models.response.BookingResponse;
import com.sdet.api.tests.base.BaseTest;
import com.sdet.api.utils.TestDataGenerator;
import io.qameta.allure.*;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Booking Management")
@Feature("Create Booking")
public class CreateBookingTests extends BaseTest {

    @Test(description = "Verify booking creation with valid dynamic payload", groups = {"smoke", "booking"})
    @Severity(SeverityLevel.BLOCKER)
    public void testCreateBookingWithValidPayload() {
        BookingRequest payload = TestDataGenerator.generateBookingPayload();
        Response response = bookingClient.createBooking(payload);

        assertThat(response.getStatusCode()).isEqualTo(200);

        BookingResponse created = response.as(BookingResponse.class);
        assertThat(created.getBookingid()).isPositive();
        assertThat(created.getBooking().getFirstname()).isEqualTo(payload.getFirstname());
        assertThat(created.getBooking().getLastname()).isEqualTo(payload.getLastname());
        assertThat(created.getBooking().getTotalprice()).isEqualTo(payload.getTotalprice());
    }

    @Test(description = "Verify create booking response matches JSON schema", groups = {"regression", "schema"})
    @Severity(SeverityLevel.CRITICAL)
    public void testCreateBookingResponseMatchesJsonSchema() {
        BookingRequest payload = TestDataGenerator.generateBookingPayload();

        bookingClient.createBooking(payload)
                .then()
                .assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/booking-response-schema.json"));
    }
}
