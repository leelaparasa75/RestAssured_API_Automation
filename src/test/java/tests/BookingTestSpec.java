package tests;

import Base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class BookingTestSpec extends BaseTest {

@Test
public void BookingSpecTest(){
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
                    response.then().statusCode(200);

                    int bookingid=response.jsonPath().getInt("bookingid");
                    System.out.println("booking id:" +bookingid );
    }
    @Test
    public void bookingTestwithHashmapPayload(){
    Map<String,Object> bookingDates=new HashMap<String,Object>();
        bookingDates.put("checkin", "2026-12-10");
        bookingDates.put("checkout", "2026-12-15");

        Map<String,Object> mappayload=new HashMap<String,Object>();
        mappayload.put("firstname", "Priya");
        mappayload.put("lastname", "Automation");
        mappayload.put("totalprice", 3000);
        mappayload.put("depositpaid", true);
        mappayload.put("bookingdates",bookingDates);

        Response response=given()
                .spec(getRequestSpec())
                .log().all()
                .body(mappayload)
                .when().post("/booking");
                response.then().spec(getResponseSpec());

        int bookingId = response.jsonPath().getInt("bookingid");
        System.out.println("Booking ID: " + bookingId);


    }

}
