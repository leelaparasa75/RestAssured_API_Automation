package tests;


import Base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class NestedJsonTestParams extends BaseTest {

    @Test
    public void nestedJsonResponseTest(){
        Response response=given()
                .spec(getRequestSpec())
                .baseUri("https://jsonplaceholder.typicode.com")
                .queryParam("userId",1)
                .when()
                .get("/posts");
        response.then().spec(getResponseSpec());
        String actaulresponse=response.asPrettyString();
        //System.out.println(actaulresponse);
        List<String> titles=response.jsonPath().getList("title");
        for(String title:titles){
           // System.out.println(title);
        }
        List<Map<String,Object>> allObjects=response.jsonPath().getList("");

        for(Map<String,Object> object:allObjects){
         //   System.out.println(object.get("id"));
          if((int)object.get("id")==5){
System.out.println(object);
            }

        }

    }
    @Test
    public void pathQueryparmTest(){
      Response response=given()
              .header("Accept","application/json")
              .baseUri("https://jsonplaceholder.typicode.com")
              .pathParams("id",5)
              .queryParam("userId",1)
              .when()
              .get("https://jsonplaceholder.typicode.com/posts/{id}");

      response.then().statusCode(200);
        System.out.println(response.asPrettyString());
        System.out.println(response.getHeaders());

    }
    @Test
    public void formParamTest(){
        Response response=given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("name","Priya")
                .formParam("job","QA")
                .when()
                .post("https://reqres.in/api/users");
    }
    @Test
    public void cookieParamTest(){
        Response response =given().spec(getRequestSpec()).log().all().when().get("/booking");
        System.out.println(response.getCookies());
    }
}
