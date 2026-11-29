package com.sdet.api.tests.booking;

import com.sdet.api.models.request.BookingRequest;
import com.sdet.api.models.response.BookingResponse;
import com.sdet.api.tests.base.BaseTest;
import com.sdet.api.utils.TestDataGenerator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Booking Management")
@Feature("Update Booking")
public class UpdateBookingTests extends BaseTest {

    @Test(description = "Verify full update of booking via PUT with auth token", groups = {"smoke", "booking"})
    @Severity(SeverityLevel.BLOCKER)
    public void testFullUpdateBookingWithPut() {
        // Create booking
        int bookingId = bookingClient.createBooking(TestDataGenerator.generateBookingPayload())
                .as(BookingResponse.class)
                .getBookingid();

        BookingRequest updatedPayload = TestDataGenerator.generateBookingPayload();
        updatedPayload.setFirstname("Suresh");
        updatedPayload.setLastname("Architect");

        Response response = bookingClient.updateBooking(bookingId, authToken, updatedPayload);
        assertThat(response.getStatusCode()).isEqualTo(200);

        BookingRequest result = response.as(BookingRequest.class);
        assertThat(result.getFirstname()).isEqualTo("Suresh");
        assertThat(result.getLastname()).isEqualTo("Architect");
    }

    @Test(description = "Verify partial update of booking via PATCH", groups = {"regression", "booking"})
    @Severity(SeverityLevel.CRITICAL)
    public void testPartialUpdateBookingWithPatch() {
        int bookingId = bookingClient.createBooking(TestDataGenerator.generateBookingPayload())
                .as(BookingResponse.class)
                .getBookingid();

        Response response = bookingClient.partialUpdateBooking(
                bookingId,
                authToken,
                Collections.singletonMap("additionalneeds", "All-Inclusive VIP Suite")
        );

        assertThat(response.getStatusCode()).isEqualTo(200);
        BookingRequest result = response.as(BookingRequest.class);
        assertThat(result.getAdditionalneeds()).isEqualTo("All-Inclusive VIP Suite");
    }

    @Test(description = "Verify update without auth token is rejected with 403 Forbidden", groups = {"regression", "security"})
    @Severity(SeverityLevel.CRITICAL)
    public void testUpdateWithoutTokenReturnsForbidden() {
        int bookingId = bookingClient.createBooking(TestDataGenerator.generateBookingPayload())
                .as(BookingResponse.class)
                .getBookingid();

        Response response = bookingClient.updateBooking(bookingId, "invalidToken123", TestDataGenerator.generateBookingPayload());
        assertThat(response.getStatusCode()).isEqualTo(403);
    }
}
