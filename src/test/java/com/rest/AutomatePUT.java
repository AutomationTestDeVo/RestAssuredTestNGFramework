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

public class AutomatePUT {

    @BeforeClass
    public void beforeclass(){

        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder().
                setBaseUri("https://api.postman.com").
                addHeader("x-api-key","PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863").
                setContentType(ContentType.JSON).
                log(LogDetail.ALL);

        RestAssured.requestSpecification = requestSpecBuilder.build();


        ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder().
                expectStatusCode(200).expectContentType(ContentType.JSON).
                log(LogDetail.ALL);

        RestAssured.responseSpecification = responseSpecBuilder.build();

    }

    @Test
    public void validate_put_bdd_Style(){

        String WorkspaceID = "d687449a-6411-4d15-82ed-42c931112fa9";
        String Payload = "{\n" +
                "    \"workspace\": {\n" +
                "        \"name\": \"Sample_PUT\",\n" +
                "        \"type\": \"personal\",\n" +
                "        \"description\": null,\n" +
                "        \"visibility\": \"public\"\n" +
                "    }\n" +
                "}";
        given().
                body(Payload).
                pathParam("workspaceID", WorkspaceID).
                when().
                put("/workspaces/{workspaceID}").
                then().
                log().all().
                assertThat().
                body("workspace.name", equalTo("Sample_PUT"),
                        "workspace.id", matchesPattern("^[a-z0-9-]{36}$"),
                        "workspace.id", equalTo(WorkspaceID));

    }
}
