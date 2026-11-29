package com.sdet.api.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.sdet.api.models.request.BookingRequest;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BookingResponse {

    @JsonProperty("bookingid")
    private int bookingid;

    @JsonProperty("booking")
    private BookingRequest booking;

    public BookingResponse() {}

    public int getBookingid() { return bookingid; }
    public void setBookingid(int bookingid) { this.bookingid = bookingid; }

    public BookingRequest getBooking() { return booking; }
    public void setBooking(BookingRequest booking) { this.booking = booking; }
}
