package tests;

import Base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import static io.restassured.RestAssured.given;

public class JsonFilePayloadintoString extends BaseTest {

    @Test
    public void getJsonFilepayload() throws IOException {
         File file=new File("src/test/java/resources/Jsonfiles/payload/payload.json");
         String payload=new String(Files.readAllBytes(file.toPath()));

         Response response=given()
                 .spec(getRequestSpec())
                 .body(payload)
                 .when()
                 .post("/booking");

        response.then().statusCode(200);
    }
}
