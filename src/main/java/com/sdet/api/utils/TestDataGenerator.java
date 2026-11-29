package com.sdet.api.utils;

import com.github.javafaker.Faker;
import com.sdet.api.models.request.BookingDates;
import com.sdet.api.models.request.BookingRequest;

import java.text.SimpleDateFormat;
import java.util.concurrent.TimeUnit;

public final class TestDataGenerator {

    private static final Faker faker = new Faker();
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    private TestDataGenerator() {}

    public static BookingRequest generateBookingPayload() {
        String checkin = sdf.format(faker.date().future(10, TimeUnit.DAYS));
        String checkout = sdf.format(faker.date().future(20, 11, TimeUnit.DAYS));

        return BookingRequest.builder()
                .firstname(faker.name().firstName())
                .lastname(faker.name().lastName())
                .totalprice(faker.number().numberBetween(100, 1500))
                .depositpaid(true)
                .bookingdates(new BookingDates(checkin, checkout))
                .additionalneeds("Breakfast and Late Checkout")
                .build();
    }
}
