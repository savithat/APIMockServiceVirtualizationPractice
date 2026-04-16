package org.mock.api;
import io.restassured.RestAssured;

import io.restassured.response.Response;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;


public class ApiMockTest {

    @BeforeTest
    public static void setUP(){
        WireMockSetUp.startWireMockServer();
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8090;
    }

    @Test
    public static void getDummyUserTest(){
        //Register the stub
        ApiMocks.getDummyUser();

        RestAssured
                .given()
                .log().all()
                .when()
                .get("/api/users")
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("savitha"));
    }

    @Test
    public static void getDummyUserWithQueryParamTest(){
        ApiMocks.getDummyUserWithQueryParam();

        RestAssured
                .given()
                .queryParam("city","Tumkur")
                .log().all()
                .when()
                .get("/api/users")
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("savitha"))
                .body("city", equalTo("Tumkur"));
    }


@Test
public static void createDummyUserTest(){
        ApiMocks.createDummyUser();

        RestAssured.given()
                .body("{\n" +
                        "    \"name\": \"Sanjana\",\n" +
                        "    \"City\": \"San Jose\"\n" +
                        "}")
                .header("Content-Type","application/json")
                .log().all()
                .when()
                .post("/api/users")
                .then()
                .log().all()
                .statusCode(201)
                .body("message", equalTo("user is created"));

    }


    @Test
    public static void deleteDummyUserTest(){
        ApiMocks.deleteDummyUser();

        Response response = RestAssured.given()
                .header("Content-Type","application/json")
                .log().all()
                .when()
                .delete("/api/users");

        int statusCode = response.getStatusCode();
        System.out.println("status code: "+statusCode);
        //not able to get the body for delete
        System.out.println("response: "+response.getBody().asString());

    }

    @AfterTest
    public static void tearDown(){
        WireMockSetUp.stopWireMockServer();
    }
}
