package com.rest;

import io.restassured.config.LogConfig;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.Set;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.Matchers.*;

public class AutomateGet {

    @Test
    public void validate_get_status_code(){

        given().
                baseUri("https://api.postman.com").
                header("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863").
                when().
                get("/workspaces").
                then().
                assertThat().statusCode(200).log().all()
                .body("workspaces.name",hasItems("My Workspace"),
                        "workspaces.type",hasItems("personal"),
                        "workspaces[0].name",is(equalTo("My Workspace"))
                        );
    }

    @Test
    public void Extract_single_value_from_response(){

        String name = given().
                    baseUri("https://api.postman.com").
                    header("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863").
                when().
                    get("/workspaces").
                then().
                    assertThat().statusCode(200).extract().response().path("workspaces.name[0]");

        //option 1
//        //extract Response
//        System.out.println("response = "+res.asString());
//        //Extract Single response from body
//        System.out.print("Workspace Name = "+res.path("workspaces[1].name"));

//        //option 2
//        JsonPath jsonpath = new JsonPath(res.asString());
//        System.out.println("workspace name = "+jsonpath.getString("workspaces[0].name"));

        //option 3

//        System.out.println("workspace name = "+ JsonPath.from(res).getString("workspaces[0].name"));

        //option 4
        System.out.println("workspaces name = "+name);
    }

    @Test
    public void hamcrest_assert_on_extracted_response(){

        String name = given().
                baseUri("https://api.postman.com").
                header("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863").
                when().
                get("/workspaces").
                then().
                    assertThat().statusCode(200).extract().response().path("workspaces[0].name");

        System.out.println("workspaces name = "+name);
        //Using Hamcrest to Assert Values (Option 1)
        assertThat(name, equalTo("My Workspace"));
        //Using TestNG to Assert Values(Option 2)
        Assert.assertEquals(name, "My Workspace");

    }

    @Test
    public void request_response_logging(){

        given().
                baseUri("https://api.postman.com").
                header("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863").
                log().all().//used for logging request(many types sre there)
                when().
                get("/workspaces").
                then().
                assertThat().
                log().all().//used for logging response(many types are there)
                statusCode(200);
    }

    @Test
    public void log_only_if_error(){

        given().
                baseUri("https://api.postman.com").
                header("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863").
                log().all().
                when().
                get("/workspaces").
                then().
                assertThat().
                log().ifError().//logging only error is there
                statusCode(200);
    }

    @Test
    public void log_only_if_validation_fails(){

        given().
                baseUri("https://api.postman.com").
                header("x-api-key","PMAK-678deafb76af6900012ab2c5-38aa8a2d47b6c3662db66dfd519429fed9").
                //Alternate options to log when validation fails
                config(config.logConfig(LogConfig.logConfig().enableLoggingOfRequestAndResponseIfValidationFails())).
                //log().ifValidationFails().//only prints if validation fails
                when().
                get("/workspaces").
                then().
                assertThat().
                //log().ifValidationFails().//only prints if validation fails
                statusCode(201);
    }

    @Test
    public void log_blacklist_header(){

        //Create a set for blacklist Multiple Header
        Set<String> headers = new HashSet<String>();
        headers.add("X-Api-Key");
        headers.add("Accept");
        given().
                baseUri("https://api.postman.com").
                header("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863").
                //Blacklist the header x-api-key
                        config(config.logConfig(LogConfig.logConfig().blacklistHeader("X-API-Key"))).
                //Blacklist Multiple Header -> Need to create Set
                        config(config.logConfig(LogConfig.logConfig().blacklistHeaders(headers))).
                        log().all().
                when().
                get("/workspaces").
                then().
                assertThat().
                statusCode(201);
    }
}