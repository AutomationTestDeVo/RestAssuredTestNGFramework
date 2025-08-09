package com.pojo;

import com.rest.pojo.collection.*;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class Collections

    {

    @BeforeClass
    public void beforeclass(){

        ResponseSpecification responseSpecification;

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
    public void complex_pojo_create_collections(){

        Header header = new Header("Content-Type", "application/json");
        List<Header> headlist = new ArrayList<Header>();
        headlist.add(header);

        Body body = new Body("raw", "\"data\\\": \\\"123\"");

        Request request = new Request("https://postman-echo.com/post","POST",headlist, body,
                "This is a sample POST Request");

        RequestRoot requestRoot = new RequestRoot("Sample POST Request",request);
        List<RequestRoot>requestrootList = new ArrayList<RequestRoot>();
        requestrootList.add(requestRoot);

        Folder folder = new Folder("This is a folder", requestrootList);
        List<Object> folderList = new ArrayList<Object>();
        folderList.add(folder);

        Info info = new Info("Sample Collection","This is just a sample collection.","https://schema.getpostman.com/json/collection/v2.1.0/collection.json");

        Collection collection = new Collection(info, folderList);

        CollectionRoot collectionRoot = new CollectionRoot(collection);


        given().
                body(collectionRoot).

        when().
                post("/collections").

        then().
                log().all();
    }


    }
