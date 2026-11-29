package com.sdet.api.tests.booking;

import com.sdet.api.models.request.BookingRequest;
import com.sdet.api.models.response.BookingResponse;
import com.sdet.api.tests.base.BaseTest;
import com.sdet.api.utils.TestDataGenerator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Booking Management")
@Feature("Retrieve Bookings")
public class GetBookingTests extends BaseTest {

    @Test(description = "Verify retrieving existing booking by ID", groups = {"smoke", "booking"})
    @Severity(SeverityLevel.BLOCKER)
    public void testGetBookingById() {
        // Create booking first
        BookingRequest payload = TestDataGenerator.generateBookingPayload();
        int bookingId = bookingClient.createBooking(payload).as(BookingResponse.class).getBookingid();

        Response response = bookingClient.getBooking(bookingId);
        assertThat(response.getStatusCode()).isEqualTo(200);

        BookingRequest retrieved = response.as(BookingRequest.class);
        assertThat(retrieved.getFirstname()).isEqualTo(payload.getFirstname());
        assertThat(retrieved.getLastname()).isEqualTo(payload.getLastname());
    }

    @Test(description = "Verify querying bookings by firstname parameter", groups = {"regression", "booking"})
    @Severity(SeverityLevel.HIGH)
    public void testGetBookingsWithQueryParams() {
        BookingRequest payload = TestDataGenerator.generateBookingPayload();
        bookingClient.createBooking(payload);

        Response response = bookingClient.getBookings(Collections.singletonMap("firstname", payload.getFirstname()));
        assertThat(response.getStatusCode()).isEqualTo(200);

        List<?> list = response.as(List.class);
        assertThat(list).isNotEmpty();
    }

    @Test(description = "Verify retrieving non-existent booking ID returns 404", groups = {"regression", "booking"})
    @Severity(SeverityLevel.NORMAL)
    public void testGetNonExistentBookingReturns404() {
        Response response = bookingClient.getBooking(999999999);
        assertThat(response.getStatusCode()).isEqualTo(404);
    }
}
