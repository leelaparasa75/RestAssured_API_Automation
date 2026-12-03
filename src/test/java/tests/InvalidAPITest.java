package tests;

import Base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class InvalidAPITest extends BaseTest {
    @Test
    public void invalidApiTest(){
        Response response=given()
                .spec(getRequestSpec())
                .pathParams("id",9997)
                .when()
                .get("/booking/{id}");
                response.then().statusCode(404);
String invalidtokenpayload= """
        {
        "firstname":"priya"
        }
        """;
                Response invalidtokenresponsecode=given()
                        .cookie("token",2345)
                        .body(invalidtokenpayload)
                        .pathParams("id",1)
                        .when()
                        .patch("/booking/{id}");
                invalidtokenresponsecode.then().statusCode(403);

    }
}
