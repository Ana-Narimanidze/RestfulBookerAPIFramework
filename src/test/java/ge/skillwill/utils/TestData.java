package ge.skillwill.utils;

import ge.skillwill.models.AuthRequest;
import ge.skillwill.models.BookingDates;
import ge.skillwill.models.BookingRequest;

public class TestData {

    public static AuthRequest createAuthRequest() {
        return new AuthRequest("admin", "password123");
    }

    public static BookingRequest createBookingRequest() {
        return new BookingRequest(
                "Skillwill",
                "Academy",
                1000,
                true,
                new BookingDates("2024-01-01", "2024-01-05"),
                "Breakfast"
        );
    }

    public static BookingRequest updateBookingRequest() {
        return new BookingRequest(
                "Skillwill",
                "Academy",
                1000,
                true,
                new BookingDates("2024-01-01", "2024-01-05"),
                "Breakfast, Lunch, Room cleaning service"
        );
    }
}
