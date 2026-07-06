package com.qacart.todo.Apis;

import com.qacart.todo.Data.Route;
import com.qacart.todo.Modules.User;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {

    public static Response register(User user){

       return  given().baseUri("https://todo.qacart.com").body(user).header("Content-Type"
                        ,"application/json")
                .when().post(Route.Register_Path)
                .then().log().all().extract().response();
    }
    public static  Response login(User user) {

       return given().baseUri("https://todo.qacart.com").body(user).header("Content-Type"
                        ,"application/json")
                .when().post(Route.Login_Path)
                .then().log().all().extract().response();

    }
}
