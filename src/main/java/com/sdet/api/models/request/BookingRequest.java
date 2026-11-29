package com.sdet.api.models.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BookingRequest {

    @JsonProperty("firstname")
    private String firstname;

    @JsonProperty("lastname")
    private String lastname;

    @JsonProperty("totalprice")
    private int totalprice;

    @JsonProperty("depositpaid")
    private boolean depositpaid;

    @JsonProperty("bookingdates")
    private BookingDates bookingdates;

    @JsonProperty("additionalneeds")
    private String additionalneeds;

    public BookingRequest() {}

    public static Builder builder() {
        return new Builder();
    }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public int getTotalprice() { return totalprice; }
    public void setTotalprice(int totalprice) { this.totalprice = totalprice; }

    public boolean isDepositpaid() { return depositpaid; }
    public void setDepositpaid(boolean depositpaid) { this.depositpaid = depositpaid; }

    public BookingDates getBookingdates() { return bookingdates; }
    public void setBookingdates(BookingDates bookingdates) { this.bookingdates = bookingdates; }

    public String getAdditionalneeds() { return additionalneeds; }
    public void setAdditionalneeds(String additionalneeds) { this.additionalneeds = additionalneeds; }

    public static class Builder {
        private final BookingRequest req = new BookingRequest();

        public Builder firstname(String firstname) { req.firstname = firstname; return this; }
        public Builder lastname(String lastname) { req.lastname = lastname; return this; }
        public Builder totalprice(int totalprice) { req.totalprice = totalprice; return this; }
        public Builder depositpaid(boolean depositpaid) { req.depositpaid = depositpaid; return this; }
        public Builder bookingdates(BookingDates bookingdates) { req.bookingdates = bookingdates; return this; }
        public Builder additionalneeds(String additionalneeds) { req.additionalneeds = additionalneeds; return this; }
        public BookingRequest build() { return req; }
    }
}
