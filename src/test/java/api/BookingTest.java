package api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

class BookingTest extends BaseTest {

    private static int create(Booking booking) {
        return given().spec(spec).body(booking)
                .when().post("/booking")
                .then().statusCode(200)
                .extract().path("bookingid");
    }

    private static String uniqueName() {
        return "Qa" + UUID.randomUUID().toString().substring(0, 8);
    }

    @Test
    @DisplayName("Health check responds")
    void ping() {
        given().spec(spec).when().get("/ping").then().statusCode(201);
    }

    @Test
    @DisplayName("A created booking can be read back and matches the schema")
    void createAndRead() {
        String lastname = uniqueName();
        int id = create(Booking.sample(lastname));

        given().spec(spec)
                .when().get("/booking/{id}", id)
                .then().statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/booking.json"))
                .body("lastname", equalTo(lastname))
                .body("bookingdates.checkin", equalTo("2027-01-10"));
    }

    @Test
    @DisplayName("Search by last name finds the booking")
    void filterByLastName() {
        String lastname = uniqueName();
        int id = create(Booking.sample(lastname));

        given().spec(spec).queryParam("lastname", lastname)
                .when().get("/booking")
                .then().statusCode(200)
                .body("bookingid", hasItem(id));
    }

    @Test
    @DisplayName("Unknown booking returns 404")
    void unknownBooking() {
        given().spec(spec).when().get("/booking/{id}", 999_999_999).then().statusCode(404);
    }

    @ParameterizedTest(name = "{0} without a token is forbidden")
    @ValueSource(strings = {"PUT", "DELETE"})
    void changesNeedAuthorization(String method) {
        int id = create(Booking.sample(uniqueName()));

        given().spec(spec).body(Booking.sample("Changed"))
                .when().request(method, "/booking/{id}", id)
                .then().statusCode(403);
    }
}
