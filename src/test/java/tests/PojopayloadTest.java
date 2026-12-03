package tests;

import Base.BaseTest;
import Utils.ExtentUtils.ExtentTestListener;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import tests.pojos.BookingDates;
import tests.pojos.BookingResponse;
import tests.pojos.CustomerDetails;

import java.io.File;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;
@Listeners(ExtentTestListener.class)
public class PojopayloadTest extends BaseTest {
    @Test
    public void payloadTest() throws JsonProcessingException {

        BookingDates dates=new BookingDates("2026-12-10","2026-12-15");
        CustomerDetails customerDetails=new CustomerDetails("priya","Automation",3000,true,"breakfast",dates);

        Response response=given()
                .spec(getRequestSpec())
                .body(customerDetails)
                .log().all()
                .when().post("/booking");
                response.then().spec(getResponseSpec());

        response.then().assertThat().body(matchesJsonSchema(new File("src/test/java/resources/schemas/booking-schema.json")));

                int bookingid=response.jsonPath().getInt("bookingid");
                System.out.println(response.statusCode());
                System.out.println(response.asPrettyString());

                System.out.println(response.jsonPath().getInt("bookingid"));
                System.out.println(response.jsonPath().getString("booking.firstname"));
                System.out.println(response.jsonPath().getString("booking.bookingdates.checkin"));
                System.out.println(response.jsonPath().getString("booking.additionalneeds"));



        ObjectMapper mapper=new ObjectMapper();
        BookingResponse bookingResponse=mapper.readValue(response.asString(),BookingResponse.class);
        System.out.println("Booking ID: " + bookingResponse.getBookingid());

        System.out.println("First Name: " +
                bookingResponse.getbooking().getFirstname());

        System.out.println("Check-in: " +
                bookingResponse.getbooking().getBookingdates().getCheckin());




    }
}
