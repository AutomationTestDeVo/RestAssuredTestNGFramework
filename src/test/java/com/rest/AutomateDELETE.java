package com.rest;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;

public class AutomateDELETE {

    @BeforeClass
    public void beforeClass(){

        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder().
                setBaseUri("https://api.postman.com").
                addHeader("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863").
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
    public void validate_delete_bdd_style(){

        String workspaceID = "f88c355f-bd16-480c-b6cf-186e1a2e2da9";
        given().
                pathParam("workspaceID", workspaceID).
                when().
                delete("/workspaces/{workspaceID}").
                then().
                log().all().
                assertThat().
                body("workspace.id", equalTo(workspaceID),
                        "workspace.id", matchesPattern("^[a-z0-9-]{36}$"));

    }
}
