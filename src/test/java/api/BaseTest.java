package api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

import static io.restassured.RestAssured.enableLoggingOfRequestAndResponseIfValidationFails;

abstract class BaseTest {
    static RequestSpecification spec;

    @BeforeAll
    static void setUp() {
        enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL);
        spec = new RequestSpecBuilder()
                .setBaseUri(System.getProperty("baseUrl", "https://restful-booker.herokuapp.com"))
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .build();
    }
}
