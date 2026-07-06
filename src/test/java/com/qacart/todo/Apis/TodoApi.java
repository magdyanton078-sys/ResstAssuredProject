package com.qacart.todo.Apis;

import com.qacart.todo.Base.Specs;
import com.qacart.todo.Data.Route;
import com.qacart.todo.Modules.Todo;
import io.restassured.response.Response;
import org.mozilla.javascript.Token;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.oauth2;

public class TodoApi {
    public static Response addtodo(Todo todo, String Token){

      return  given().spec(Specs.GetRequestSpec()).body(todo).auth().oauth2(Token)
                .when().post(Route.Todos_Route)
                .then().log().all().extract().response();
    }
    public  static Response deleteTodo(String Token,String TaskId){
    return     given().baseUri("https://todo.qacart.com").header("Content-Type"
                        ,"application/json").auth().oauth2(Token)
                .when().delete(Route.Todos_Route +"/"+ TaskId);
    }
    public  static Response GetTodo( String TaskId,String Token){
        return given().baseUri("https://todo.qacart.com").header("Content-Type"
                        ,"charset=UTF-8").auth().oauth2(Token)
                .when().get(Route.Todos_Route +"/"+ TaskId)
                .then().log().all().extract().response();
    }
}
