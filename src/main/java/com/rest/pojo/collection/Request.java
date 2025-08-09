package com.rest.pojo.collection;

import java.util.List;

public class Request {

    private String url;
    private String method;
    List<Header> head;
    Body body;
    private String description;

    public Request(){
    }

    public Request(String url, String method, List<Header> head, Body body,String description ){

        this.url = url;
        this.method = method;
        this.head = head;
        this.body = body;
        this.description = description;

    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Body getBody() {
        return body;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public List<Header> getHead() {
        return head;
    }

    public void setHead(List<Header> head) {
        this.head = head;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }


}
