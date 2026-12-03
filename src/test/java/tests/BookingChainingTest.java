package tests;

import Base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import tests.pojos.BookingDates;
import tests.pojos.CustomerDetails;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;

public class BookingChainingTest extends BaseTest{
    int bookingid=0;
    @Test
    public void apiChainingTest(){
        BookingDates dates=new BookingDates("2026-12-10", "2026-12-15");
        CustomerDetails bookingdetails=new CustomerDetails("Priya", "Kumar", 3000,
                true, "Breakfast", dates);

        Response response=given()
                .spec(getRequestSpec())
                .body(bookingdetails)
                .when()
                .post("/booking");
                response.then().statusCode(200);
        bookingid=response.jsonPath().getInt("bookingid");

        Response bookinggetresponse=given()
                .spec(getRequestSpec())
                .pathParam("id",bookingid)
                .when()
                .get("/booking/{id}");
        //System.out.println(bookinggetresponse.asPrettyString());

        Response bookingputresponse=given()
                .spec(getRequestSpec())
                .pathParam("id",bookingid)
                .when()
                .put("/booking/{id}");
       // System.out.println(bookinggetresponse.asPrettyString());

        String patchpayload= """
                {
                "firstname": "PriyaUpdated"
                }
                """;
        Response bookingpatchresponse=given()
                .spec(getRequestSpec())
                .body(patchpayload)
                .pathParam("id",bookingid)
                .when()
                .patch("/booking/{id}");
        bookingpatchresponse.then().statusCode(200);

        Response bookingdeleteResponse =given()
                .spec(getRequestSpec())
                .pathParam("id",bookingid)
                .when()
                .delete("/booking/{id}");
        bookingdeleteResponse.then().statusCode(201);

Response bookingdeleteresponse=given()
        .spec(getRequestSpec())
        .pathParam("id",bookingid)
        .body(bookingdetails)
        .when()
        .get("/booking{id}");
        bookingdeleteresponse.then().statusCode(404);




    }

}
