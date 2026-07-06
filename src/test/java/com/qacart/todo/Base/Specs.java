package com.qacart.todo.Base;

import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

public class Specs {
    public static String getenv(){
       String env= System.getProperty("env","Production");
       String BaseuURL;
       switch (env){
           case "Production":
               BaseuURL="https://todo.qacart.com";
               break;
           case "Local":
               BaseuURL="http://localhost:8080";
               break;
           default:
               throw new RuntimeException("Environment is not Supported");

       }
       return BaseuURL;
    }

    public  static  RequestSpecification  GetRequestSpec(){

      return  given().baseUri("https://todo.qacart.com").header("Content-Type"
                ,"application/json");
    }
}
