package com.rest;

import com.rest.pojo.simple.Simplepojo;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class SimplePOJO {

    @BeforeClass
    public void beforeclass(){

        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder().
                setBaseUri("https://c08d687f-c32a-4813-891b-a12bdd1abba6.mock.pstmn.io").
                setContentType(ContentType.JSON).
                log(LogDetail.ALL);

        RestAssured.requestSpecification = requestSpecBuilder.build();

        ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder().
                expectStatusCode(200).
                expectContentType(ContentType.JSON).
                log(LogDetail.ALL);

        RestAssured.responseSpecification = responseSpecBuilder.build();

    }

    @Test
    public void simplepojo_test1(){

        //Simplepojo simplepojo = new Simplepojo("Value1", "Value2");

        //Using empty parameterazie constructor

        Simplepojo simplepojo = new Simplepojo();
        simplepojo.setKey1("Value1");
        simplepojo.setKey2("Value2");

        given().
                body(simplepojo).
                when().
                    post("/pojoPost").
                then().
                    log().all().
                    assertThat().statusCode(200);

    }

}
