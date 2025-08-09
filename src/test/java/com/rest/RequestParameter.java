package com.rest;

import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.*;

public class RequestParameter {

    @Test
    public void single_query_parameter(){

        given().
                baseUri("https://postman-echo.com/").
                param("foo1", "bar1").
                when().
                get("/get").
                then().
                log().all().
                assertThat().
                statusCode(200);

    }

    @Test
    public void multiple_query_parameter(){

        HashMap<String, String>queryparam = new HashMap<String, String>();
        queryparam.put("foo1", "bar1");
        queryparam.put("foo2","bar2");

        given().
                baseUri("https://postman-echo.com/").
                //param("foo1", "bar1").
                //param("foo2","bar2").
                        queryParams(queryparam).
                when().
                get("/get").
                then().
                log().all().
                assertThat().
                statusCode(200);

    }

    @Test
    public void multivalue_query_parameter(){

        given().
                baseUri("https://postman-echo.com/").
                queryParam("foo1","bar1, bar2, bar3").
                when().
                get("/get").
                then().
                log().all().
                assertThat().
                statusCode(200);

    }

    @Test
    public void form_urlencoded(){

        given().
                baseUri("https://postman-echo.com/").
                formParam("foo1","bar1").
                formParam("foo 2", "bar 2").
                when().
                get("/get").
                then().
                log().all().
                assertThat().
                statusCode(200);

    }
}
