package tests;

import Base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ResponseSpecTest extends BaseTest {

    @Test
    public  int getBookingIdFromResponseSpec(){
        String bodypayload= """
            {
            "firstname": "Priya",
                                "lastname": "Automation",
                                "totalprice": 2000,
                                "depositpaid": true,
                                "bookingdates": {
                                    "checkin": "2026-12-10",
                                    "checkout": "2026-12-15"
                                },
                                "additionalneeds": "Breakfast"
            }
            """;
        Response response=given()
                .spec(getRequestSpec())
                .body(bodypayload)
                .when().post("/booking");

                response.then().spec(getResponseSpec());
                int bookingid=response.jsonPath().getInt("bookingid");
                System.out.println("booking id:"+bookingid);
        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Content-Type: " + response.getContentType());
        System.out.println("Body: " + response.asString());
        return bookingid;
    }
}
