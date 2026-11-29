package com.sdet.api.clients;

import com.sdet.api.constants.Endpoints;
import com.sdet.api.models.request.BookingRequest;
import com.sdet.api.specs.SpecBuilder;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class BookingClient {

    @Step("Create new booking with payload")
    public Response createBooking(BookingRequest bookingRequest) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .body(bookingRequest)
                .when()
                .post(Endpoints.BOOKING);
    }

    @Step("Fetch booking by ID: {bookingId}")
    public Response getBooking(int bookingId) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", bookingId)
                .when()
                .get(Endpoints.BOOKING_BY_ID);
    }

    @Step("Query bookings with query parameters")
    public Response getBookings(Map<String, ?> queryParams) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .queryParams(queryParams)
                .when()
                .get(Endpoints.BOOKING);
    }

    @Step("Update booking ID: {bookingId} with PUT (full update)")
    public Response updateBooking(int bookingId, String token, BookingRequest payload) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", bookingId)
                .header("Cookie", "token=" + token)
                .body(payload)
                .when()
                .put(Endpoints.BOOKING_BY_ID);
    }

    @Step("Partial update booking ID: {bookingId} with PATCH")
    public Response partialUpdateBooking(int bookingId, String token, Map<String, Object> partialFields) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", bookingId)
                .header("Cookie", "token=" + token)
                .body(partialFields)
                .when()
                .patch(Endpoints.BOOKING_BY_ID);
    }

    @Step("Delete booking ID: {bookingId}")
    public Response deleteBooking(int bookingId, String token) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", bookingId)
                .header("Cookie", "token=" + token)
                .when()
                .delete(Endpoints.BOOKING_BY_ID);
    }
}
