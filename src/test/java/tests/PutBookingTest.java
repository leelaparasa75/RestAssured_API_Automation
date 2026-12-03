package tests;

import Base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PutBookingTest extends BaseTest {
    ResponseSpecTest responseSpecTest=new ResponseSpecTest();

@Test
    public void putBooking(){


        String payload = """
                {
                    "firstname": "Priya",
                    "lastname": "Updated",
                    "totalprice": 2500,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-12-10",
                        "checkout": "2026-12-15"
                    },
                    "additionalneeds": "Lunch"
                }
                """;

        int Bookingid=responseSpecTest.getBookingIdFromResponseSpec();
        Response response=given()
                .spec(getRequestSpec())
                .body(payload)
                .when()
                .put("/booking/"+ Bookingid);

        response.then().spec(getResponseSpec());

    }
}
