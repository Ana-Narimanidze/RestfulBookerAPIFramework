package ge.skillwill.steps;

import ge.skillwill.config.SpecBuilder;
import ge.skillwill.utils.TestData;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BookingSteps {

    @Step("Create booking")
    public Response createBooking() {

        return given()
                .spec(SpecBuilder.getRequestSpec())
                .body(TestData.createBookingRequest())
                .when()
                .post("/booking");
    }

    @Step("Get booking by id: {bookingId}")
    public Response getBooking(int bookingId) {

        return given()
                .spec(SpecBuilder.getRequestSpec())
                .when()
                .get("/booking/" + bookingId);
    }

    @Step("Update only additionalneeds for booking id: {bookingId}")
    public Response updateBooking(int bookingId, String token) {

        return given()
                .spec(SpecBuilder.getRequestSpec())
                .cookie("token", token)
                .body("{\"additionalneeds\":\"Breakfast, Lunch, Room cleaning service\"}")
                .when()
                .patch("/booking/" + bookingId);
    }

    @Step("Delete booking by id: {bookingId}")
    public Response deleteBooking(int bookingId, String token) {

        return given()
                .spec(SpecBuilder.getRequestSpec())
                .cookie("token", token)
                .when()
                .delete("/booking/" + bookingId);
    }
}