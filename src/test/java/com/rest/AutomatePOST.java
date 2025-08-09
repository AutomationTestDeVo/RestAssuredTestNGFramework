package com.rest;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.config.EncoderConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class AutomatePOST {

    @BeforeClass
    public void beforeClass() {
        RequestSpecBuilder requestspec = new RequestSpecBuilder().
                setBaseUri("https://api.postman.com").
                addHeader("x-api-key", "PMAK-678deafb76af6900012ab2c5-8600febfd360cc7bc37e132c26dc42c863").
                //encoderConfig
                setConfig(config.encoderConfig(EncoderConfig.encoderConfig().
                        appendDefaultContentCharsetToContentTypeIfUndefined(false))).
                setContentType(ContentType.JSON).
                log(LogDetail.ALL);

        RestAssured.requestSpecification = requestspec.build();

        ResponseSpecBuilder responsespec = new ResponseSpecBuilder().
                expectStatusCode(200).
                expectContentType(ContentType.JSON).
                log(LogDetail.ALL);

        RestAssured.responseSpecification = responsespec.build();
    }

    @Test
    public void validate_post_request_bdd_style() {

        String payload = "{\n" +
                "    \"workspace\": {\n" +
                "        \"id\": \"ad67af56-ee58-4804-9468-865bb913348f\",\n" +
                "        \"name\": \"Hello Workspace\",\n" +
                "        \"type\": \"personal\",\n" +
                "        \"description\": null,\n" +
                "        \"visibility\": \"public\"\n" +
                "    }\n" +
                "}";

        given().
                body(payload).
                when().
                post("/workspaces").
                then().
                assertThat()
                .body(
                        "workspace.name", equalTo("Hello Workspace"),
                        "workspace.id", matchesPattern("^[a-z0-9-]{36}$"));
    }

    @Test
    public void validate_post_request_non_bdd_style() {

        String payload = "{\n" +
                "    \"workspace\": {\n" +
                "        \"id\": \"ad67af56-ee58-4804-9468-865bb913348f\",\n" +
                "        \"name\": \"Hello Workspace1\",\n" +
                "        \"type\": \"personal\",\n" +
                "        \"description\": null,\n" +
                "        \"visibility\": \"public\"\n" +
                "    }\n" +
                "}";

        Response response = with().body(payload).post("/workspaces");

        //assertThat(response.path("workspaces.name"), equalTo("Hello Workspace1"));
        assertThat(response.path("workspace.id"), matchesPattern("^[a-z0-9-]{36}$"));

    }

    @Test
    public void validate_post_request_file_upload(){

        File file = new File("src/main/resources/CreateWorkspacePayload.json");

        given().
                body(file).
                when().

                post("/workspaces").

                then().
                log().all().assertThat().
                body(
                        "workspace.name", equalTo("Second Workspace"),
                        "workspace.id", matchesPattern("^[a-z0-9-]{36}$"));
    }

    @Test //create a new workspace
    public void validate_post_request_payload_as_map(){

        HashMap<String, Object>mainObjects = new HashMap<String, Object>();

        HashMap<String, String>nestedObjects = new HashMap<String, String>();
        nestedObjects.put("name","helloTesting");
        nestedObjects.put("type","personal");
        nestedObjects.put("visibility","personal");
        nestedObjects.put("createdBy","39438417");

        mainObjects.put("workspace",nestedObjects);

        given().
                body(mainObjects).
                when().
                post("/workspaces").
                then().
                log().all().
                assertThat().
                body(
                        "workspace.name", equalTo("helloTesting")
                );
    }


}
