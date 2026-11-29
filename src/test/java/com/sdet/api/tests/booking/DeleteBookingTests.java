package com.sdet.api.tests.booking;

import com.sdet.api.models.response.BookingResponse;
import com.sdet.api.tests.base.BaseTest;
import com.sdet.api.utils.TestDataGenerator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Booking Management")
@Feature("Delete Booking")
public class DeleteBookingTests extends BaseTest {

    @Test(description = "Verify deleting booking with valid auth token", groups = {"smoke", "booking"})
    @Severity(SeverityLevel.BLOCKER)
    public void testDeleteBookingWithAuthToken() {
        int bookingId = bookingClient.createBooking(TestDataGenerator.generateBookingPayload())
                .as(BookingResponse.class)
                .getBookingid();

        Response response = bookingClient.deleteBooking(bookingId, authToken);
        assertThat(response.getStatusCode())
                .as("Delete status code is 201 Created in Restful-Booker API")
                .isEqualTo(201);

        // Verify record is deleted
        Response getResponse = bookingClient.getBooking(bookingId);
        assertThat(getResponse.getStatusCode()).isEqualTo(404);
    }

    @Test(description = "Verify delete without valid auth token returns 403 Forbidden", groups = {"regression", "security"})
    @Severity(SeverityLevel.CRITICAL)
    public void testDeleteWithoutTokenReturnsForbidden() {
        int bookingId = bookingClient.createBooking(TestDataGenerator.generateBookingPayload())
                .as(BookingResponse.class)
                .getBookingid();

        Response response = bookingClient.deleteBooking(bookingId, "badToken");
        assertThat(response.getStatusCode()).isEqualTo(403);
    }
}
