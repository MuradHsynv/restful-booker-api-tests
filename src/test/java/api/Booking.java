package api;

record Booking(String firstname, String lastname, int totalprice, boolean depositpaid,
               Dates bookingdates, String additionalneeds) {

    record Dates(String checkin, String checkout) {}

    static Booking sample(String lastname) {
        return new Booking("Test", lastname, 150, true, new Dates("2027-01-10", "2027-01-15"), "Breakfast");
    }
}
