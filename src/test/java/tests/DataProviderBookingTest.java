package tests;

import Base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import tests.pojos.BookingDates;
import tests.pojos.CustomerDetails;

import static io.restassured.RestAssured.given;

public class DataProviderBookingTest extends BaseTest {

    @DataProvider(name= "testdata")
        public Object[][] getBookingtestData(){
            return new Object[][]{

                    {"Priya", "Kumar", 3000, true, "Breakfast", "2026-12-10", "2026-12-15"},
                    {"Rahul", "Sharma", 4000, false, "Lunch", "2026-12-12", "2026-12-18"},
                    {"John", "Smith", 2500, true, "Dinner", "2026-12-15", "2026-12-20"}

            };
        }
        @Test(dataProvider="testdata")
    public void createBooking(String firstname,String Lastname,int totalprice,boolean depositpaid,String additionaldetails,String checkin,String checkout){
        System.out.println(firstname);
            System.out.println(Lastname);
            System.out.println(totalprice);

            BookingDates dates=new BookingDates(checkin,checkout);

            CustomerDetails Bookingdetails=new CustomerDetails(firstname,Lastname,totalprice,depositpaid,additionaldetails,dates);

            Response response=given()
                    .spec(getRequestSpec())
                    .body(Bookingdetails)
                    .when()
                    .post("/booking");
            System.out.println(response.jsonPath().getString(Bookingdetails.getFirstname()));


        }




    }

