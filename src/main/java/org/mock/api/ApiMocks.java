package org.mock.api;
import com.github.tomakehurst.wiremock.client.WireMock;

import static com.github.tomakehurst.wiremock.client.WireMock.*;


public class ApiMocks
{

    public static void getDummyUser(){

        //create a stub for getUser
        //u can use "urlPathEqualTo" instead of "urlEqualto"
        stubFor(get(urlEqualTo("/api/users"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type","application/json")
                        .withBody("{ \n" +
                                "\"name\" : \"savitha\"\n" +
                                "}\n")));
    }


    public static void getDummyUserWithQueryParam(){

        //create a stub for getUser
        stubFor(get(urlPathEqualTo("/api/users"))
                .withQueryParam("city",equalTo("Tumkur"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type","application/json")
                        .withBody("{ \n" +
                                "\"name\" : \"savitha\",\n" +
                                "\"city\":\"Tumkur\"\n" +
                                "}")));
    }

    public static void createDummyUser(){
        stubFor(post(urlPathEqualTo("/api/users"))
                .withHeader("Content-Type", WireMock.equalTo("application/json"))
                .withRequestBody(equalToJson("{\n" +
                        "    \"name\": \"Sanjana\",\n" +
                        "    \"City\": \"San Jose\"\n" +
                        "}"))
                .willReturn(aResponse()
                        .withHeader("Content-Type","application/json")
                        .withStatus(201)
                        .withBody("{\n" +
                                "    \"message\": \"user is created\"\n" +
                                "}")));
    }


    public static void deleteDummyUser(){
        stubFor(delete(urlEqualTo("/api/users"))
                .withHeader("Content-Type", WireMock.equalTo("application/json"))
                .willReturn(aResponse()
                        .withStatus(204)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\n" +
                                "    \"message\": \"user is deleted\"\n" +
                                "}")));
    }

}


