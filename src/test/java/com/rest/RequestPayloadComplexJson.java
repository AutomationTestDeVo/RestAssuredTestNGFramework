package com.rest;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.config.EncoderConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class RequestPayloadComplexJson {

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
    public void validate_post_request_payload_complex_json(){

        List<Integer> idArrayList = new ArrayList<Integer>();
        idArrayList.add(5);
        idArrayList.add(9);

        HashMap<String, Object> batterHashmap2 = new HashMap<String, Object>();
        batterHashmap2.put("id", idArrayList);
        batterHashmap2.put("type", "Chocolate");

        HashMap<String, Object> batterHashmap1 = new HashMap<String,Object>();
        batterHashmap1.put("id", "1001");
        batterHashmap1.put("type", "Regular");

        List<HashMap<String, Object>> batters = new ArrayList<HashMap<String, Object>>();
        batters.add(batterHashmap1);
        batters.add(batterHashmap2);

        List<String> typeArrayList = new ArrayList<String>();
        typeArrayList.add("test 1");
        typeArrayList.add("test 2");

        HashMap<String, Object> topping2 = new HashMap<String, Object>();
        topping2.put("id","5002");
        topping2.put("type", typeArrayList);

        HashMap<String, Object> topping1 = new HashMap<String, Object>();
        topping1.put("id", "5001");
        topping1.put("type", "None");

        List<HashMap<String, Object>>topping = new ArrayList<HashMap<String, Object>>();
        topping.add(topping1);
        topping.add(topping2);

        HashMap<String, Object> mainjson = new HashMap<String, Object>();
        mainjson.put("id", "0001");
        mainjson.put("type", "donut");
        mainjson.put("name","Cake");
        mainjson.put("ppu", "0.55");
        mainjson.put("batters", batters);
        mainjson.put("topping", topping);


        given().
                body(mainjson).
                when().
                        post("/postComplexJson").
                then().
                        log().all().
        assertThat().body("msg", equalTo("success"));

    }
}
