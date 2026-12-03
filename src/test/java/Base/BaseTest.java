package Base;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.AuthenticationSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

import static io.restassured.RestAssured.expect;
import static io.restassured.RestAssured.given;


public class BaseTest{


    @BeforeClass
    public void setup() throws IOException {
        ConfigReader.loadProperties();
        String url=ConfigReader.getValue("base.url");
        RestAssured.baseURI=url;


    }

    public  RequestSpecification getRequestSpec(){
        AuthUtil token=new AuthUtil();
        return  given()
                .contentType("application/json")
                .cookie("token", token.generateToken());
    }
    public  ResponseSpecification getResponseSpec(){
        return expect()
                .statusCode(200)
                .contentType(ContentType.JSON);

    }
}