package com.qacart.pojoClass;

import static  io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class TestCase {
    @Test
    public  void test(){
        given().log().all().baseUri("https://6a467e95a268c8be2ce7fa83.mockapi.io")
                .when().get("/api/v1/users")
                .then().log().ifValidationFails().assertThat().body("[0].name",equalTo("Claudia Jacobi"));
           /*  Response res= given().log().all().baseUri("https://6a467e95a268c8be2ce7fa83.mockapi.io")
             .when().get("/api/v1/users")
             .then().extract().response()
              //.log().all().assertThat().statusCode(200).assertThat().body("[0].name",is(equalTo("Claudia Jacobi")),"name",hasItem("Barry Keebler"),"name",hasItems("Barry Keebler","Terrance Langworth"),"name",not(hasItem("Terrance Langwort")),"name",not(empty()),"name",hasSize(24),"createdAt",everyItem(startsWith("2026")),"[0]",hasKey("avatar"),"[0]",hasValue("Algeria"),"[0]",hasEntry("id","1"))
              ;
       String name= JsonPath.from(res.asString()).getString("[1].name");
             String Name=res.path("[0].name");
        System.out.println(res.asString());
        System.out.println(Name);
        System.out.println(name);
        String Age=given().baseUri("https://6a467e95a268c8be2ce7fa83.mockapi.io")
                .when().get("/api/v1/users")
                .then().extract().response().path("[0].Age");
        System.out.println(Age);*/


    }

}
