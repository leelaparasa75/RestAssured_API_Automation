package tests.StepDefnitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BookingSteps {
    Response response;
    @Given("I have booking details")
    public void bookingTest(){
        System.out.println("Booking details are ready");
    }

    @When("I send a post request to create booking")
    public void postAPIreq(){
         response = given()
                .contentType(ContentType.JSON)
                .body("{\"firstname\":\"Priya\",\"lastname\":\"Kumar\",\"totalprice\":3000,\"depositpaid\":true,\"bookingdates\":{\"checkin\":\"2026-12-10\",\"checkout\":\"2026-12-15\"}}")
                .when()
                .post("https://restful-booker.herokuapp.com/booking");
    }
    @Then("Verify he status code should be 200")
    public void verify_status_code() {
        response.then().statusCode(200);
    }

}
