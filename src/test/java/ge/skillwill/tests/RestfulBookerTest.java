package ge.skillwill.tests;

import ge.skillwill.steps.AuthSteps;
import ge.skillwill.steps.BookingSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Restful Booker API Tests")
public class RestfulBookerTest {

    AuthSteps authSteps = new AuthSteps();
    BookingSteps bookingSteps = new BookingSteps();

    static int bookingId;
    static String token;

    @Test(priority = 1, groups = {"smoke", "regression"})
    @Story("Create token and booking")
    @Description("Create booking, validate booking data and update booking")
    public void bookingFlowTest() {

        System.out.println("Creating token...");
        token = authSteps.createToken();
        System.out.println("Token created successfully");
        System.out.println("Token: " + token);

        System.out.println("Creating booking...");
        Response createBookingResponse = bookingSteps.createBooking();

        createBookingResponse
                .then()
                .statusCode(200);

        bookingId = createBookingResponse
                .jsonPath()
                .getInt("bookingid");

        System.out.println("Booking created successfully");
        System.out.println("Booking ID: " + bookingId);

        System.out.println("Getting booking information...");
        Response getBookingResponse = bookingSteps.getBooking(bookingId);

        getBookingResponse
                .then()
                .statusCode(200);

        Assert.assertEquals(
                getBookingResponse.jsonPath().getString("firstname"),
                "Skillwill"
        );

        Assert.assertEquals(
                getBookingResponse.jsonPath().getString("lastname"),
                "Academy"
        );

        Assert.assertEquals(
                getBookingResponse.jsonPath().getBoolean("depositpaid"),
                true
        );

        System.out.println("Booking data validated successfully");

        System.out.println("Updating booking...");
        Response updateBookingResponse =
                bookingSteps.updateBooking(bookingId, token);

        updateBookingResponse
                .then()
                .statusCode(200);

        System.out.println("Booking updated successfully");

        System.out.println("Getting updated booking information...");
        Response updatedBookingResponse =
                bookingSteps.getBooking(bookingId);

        Assert.assertEquals(
                updatedBookingResponse
                        .jsonPath()
                        .getString("additionalneeds"),
                "Breakfast, Lunch, Room cleaning service"
        );

        System.out.println("Updated additionalneeds validated successfully");
    }

    @Test(priority = 2,
            groups = {"regression"},
            dependsOnMethods = "bookingFlowTest")
    @Story("Delete booking")
    @Description("Delete booking and validate booking is deleted")
    public void deleteBookingTest() {

        System.out.println("Deleting booking...");
        Response deleteResponse =
                bookingSteps.deleteBooking(bookingId, token);

        deleteResponse
                .then()
                .statusCode(201);

        System.out.println("Booking deleted successfully");

        System.out.println("Checking deleted booking...");
        Response getDeletedBooking =
                bookingSteps.getBooking(bookingId);

        getDeletedBooking
                .then()
                .statusCode(404);

        System.out.println("Booking deletion validated successfully");
    }
}
