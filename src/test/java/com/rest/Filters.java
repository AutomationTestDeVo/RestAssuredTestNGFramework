package com.rest;

import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;

import static io.restassured.RestAssured.given;

public class Filters {

    @Test
    public void filters() throws FileNotFoundException {

        PrintStream FileOutPutStream = new PrintStream(new File("restassured.log"));

        given().
                baseUri("https://postman-echo.com/").

                //printing logs in file

                        filter(new RequestLoggingFilter(FileOutPutStream)).
                        filter(new ResponseLoggingFilter(FileOutPutStream)).

        //        filter(new RequestLoggingFilter(LogDetail.HEADERS)).
        //        filter(new ResponseLoggingFilter(LogDetail.STATUS)).
                when().
                get("/get").
                then().
                //log().all().
                assertThat().
                statusCode(200);

    }
}
