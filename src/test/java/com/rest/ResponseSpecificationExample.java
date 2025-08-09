package com.rest;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.get;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class ResponseSpecificationExample {


    @BeforeClass
    public void beforeClass(){
//        requestSpecification  = given().
//                baseUri("https://api.postman.com").
//                header("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863");

        //Using RequectSpec Builder

        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();
        requestSpecBuilder.setBaseUri("https://api.postman.com");
        requestSpecBuilder.addHeader("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863");
        requestSpecBuilder.log(LogDetail.ALL);
        RestAssured.requestSpecification = requestSpecBuilder.build();

//        responseSpecification = RestAssured.expect().statusCode(200).
//                contentType(ContentType.JSON);

        //Using ResponseSpec Builder

        ResponseSpecBuilder responsespecBuilder = new ResponseSpecBuilder().expectStatusCode(200).
                expectContentType(ContentType.JSON).
                log(LogDetail.ALL);

        RestAssured.responseSpecification = responsespecBuilder.build();
    }

    //Non - BDD Style
    @Test
    public void vaildate_status_code(){

        get("/workspaces").then().
                log().all();
    }

    @Test
    public void validate_response_body(){

        Response response = get("/workspaces").then()
                .extract().response();
        assertThat(response.path("workspaces[0].name").toString(),equalTo("My Workspace"));
    }
}
