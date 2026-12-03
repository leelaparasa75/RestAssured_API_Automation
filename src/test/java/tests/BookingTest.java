package tests;

import Base.AuthUtil;
import Base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;


public class BookingTest extends BaseTest {
AuthUtil token=new AuthUtil();
    @Test
    public void bookAPI(){
        String tokenkey= token.generateToken();
        String payloadBody= """
                {
                "firstname": "Priya",
                                    "lastname": "Test",
                                    "totalprice": 1500,
                                    "depositpaid": true,
                                    "bookingdates": {
                                        "checkin": "2026-12-10",
                                        "checkout": "2026-12-15"
                                    },
                                    "additionalneeds": "Breakfast"
                }
                """;
      Response response=  given()
                .contentType("application/json")
                .cookie("token",tokenkey)
                .body(payloadBody)
                  .when()
                     .post("/booking");
                response.then().statusCode(200);
      int bookingId=response.jsonPath().getInt("bookingid");

      System.out.println("Booking id"+bookingId);




    }
}
