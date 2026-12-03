package Base;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class AuthUtil  extends BaseTest{


    public  String generateToken(){
        String payloadBody= """
                {
                "username":"admin",
                "password":"password123"
                }
                """;
        Response response=given().contentType("application/json")
                .body(payloadBody)
                .when().post("/auth");

        response.then() .statusCode(200);
        String token = response.path("token");
        System.out.println(token);
        return token;


    }
}

