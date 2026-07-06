package com.qacart.todo.TestCases;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

import com.qacart.todo.Apis.TodoApi;
import com.qacart.todo.Data.Errors;
import com.qacart.todo.Modules.GetTodoResponse;
import com.qacart.todo.Modules.Todo;
import com.qacart.todo.Steps.TodoSteps;
import com.qacart.todo.Steps.UserSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
@Feature("Todo Feature")
public class TodoTest {
    @Story("Should Be Able To Todo")
    @Test(description = "Should Be Able To Todo")
    public void ShouldBeAbleToTodo(){

        Todo todo= TodoSteps.GenerateTodo();

        String Token= UserSteps.GetToken();
        Response response = TodoApi.addtodo(todo, Token);
           /* HashMap<String,String> Body=new HashMap<>();

            Body.put("isCompleted","false");
            Body.put("item","learn Appium");*/
     /* Response response= given().baseUri("https://todo.qacart.com").body(todo).header("Content-Type"
                            ,"application/json").auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjZhNDk0YmJkZmVhNTU2MDAxNThmMDAyOCIsImZpcnN0TmFtZSI6IkFudG9uaW91cyIsImxhc3ROYW1lIjoiTWFnZHkiLCJpYXQiOjE3ODMxODg0MTN9.vii_z2flj-AiFxQO0rsTLwGAJzziMe-9IndV3Lp8wV8")
                    .when().post("/api/v1/tasks")
                    .then().log().all().extract().response();*/

      Todo returnedTodo=response.body().as(Todo.class);
      assertThat(response.statusCode(),equalTo(201));
      assertThat(returnedTodo.getCompleted(),equalTo(todo.getCompleted()));
      assertThat(returnedTodo.getItem(),equalTo(todo.getItem()));

                    //.statusCode(201);
        }
        @Story("Should Not Be Able To Todo If IsCompleted Is Missing")
    @Test(description = "Should Not Be Able To Todo If IsCompleted Is Missing")
    public void ShouldNotBeAbleToTodoIfIsCompletedIsMissing(){
        Todo todo=new Todo("learn Appium");
        String Token= UserSteps.GetToken();
        Response response = TodoApi.addtodo(todo, Token);

        /*HashMap<String,String> Body=new HashMap<>();

        ;
        Body.put("item","learn Appium");*/
 /*    Response response=   given().baseUri("https://todo.qacart.com").body(todo).header("Content-Type"
                        ,"application/json").auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjZhNDk0YmJkZmVhNTU2MDAxNThmMDAyOCIsImZpcnN0TmFtZSI6IkFudG9uaW91cyIsImxhc3ROYW1lIjoiTWFnZHkiLCJpYXQiOjE3ODMxODg0MTN9.vii_z2flj-AiFxQO0rsTLwGAJzziMe-9IndV3Lp8wV8")
                .when().post("/api/v1/tasks")
                .then().log().all().extract().response();*/

     Error ReturnedError =response.body().as(Error.class);
     assertThat(response.statusCode(),equalTo(400));
     assertThat(ReturnedError.getMessage(),equalTo(Errors.IS_COMPLETED_IS_REQUIRED));
                //.statusCode(400).body("message",equalTo("\"isCompleted\" is required"));
    }
    @Story("Should Be Able To Get All Todos")
    @Test(description = "Should Be Able To Get All Todos")
    public void ShouldBeAbleToGetAllTodos(){

        Todo todo= TodoSteps.GenerateTodo();

        String Token= UserSteps.GetToken();
        TodoApi.addtodo(todo,Token);
      //  Response response = TodoApi.GetTodo(Token);



      /*  Response response=given().baseUri("https://todo.qacart.com").header("Content-Type"
                        ,"application/json").auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjZhNDk0YmJkZmVhNTU2MDAxNThmMDAyOCIsImZpcnN0TmFtZSI6IkFudG9uaW91cyIsImxhc3ROYW1lIjoiTWFnZHkiLCJpYXQiOjE3ODMxODg0MTN9.vii_z2flj-AiFxQO0rsTLwGAJzziMe-9IndV3Lp8wV8")
                .when().get("/api/v1/tasks/6a4abd3d5be5ca001550e8cc")
                .then().log().all().extract().response();*/
       /* GetTodoResponse returnedResponse =
                response.body().as(GetTodoResponse.class);

        Todo returnedTodo =
                returnedResponse.getTasks().get(0);

        assertThat(returnedTodo.getItem(), equalTo(todo.getItem()));
       /* Todo ReturnedTodo= response.body().as(Todo.class);
        assertThat(response.statusCode(),equalTo(200));
        assertThat(ReturnedTodo.getItem(),equalTo("learn Appium"));*/
                //.statusCode(200).body("item",equalTo("learn Appium"));*/
    }
    @Story("Should Be Able To Get Todo")
    @Test(description = "Should Be Able To Get Todo")


    public void ShouldBeAbleToGeTodo(){

        Todo todo= TodoSteps.GenerateTodo();

        String Token= UserSteps.GetToken();
        String TaskId=TodoSteps.GetTodoID(todo,Token);
        Response response = TodoApi.GetTodo(TaskId,Token);


      /*  Response response=given().baseUri("https://todo.qacart.com").header("Content-Type"
                        ,"application/json").auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjZhNDk0YmJkZmVhNTU2MDAxNThmMDAyOCIsImZpcnN0TmFtZSI6IkFudG9uaW91cyIsImxhc3ROYW1lIjoiTWFnZHkiLCJpYXQiOjE3ODMxODg0MTN9.vii_z2flj-AiFxQO0rsTLwGAJzziMe-9IndV3Lp8wV8")
                .when().get("/api/v1/tasks/6a4abd3d5be5ca001550e8cc")
                .then().log().all().extract().response();*/
        Todo ReturnedTodo= response.body().as(Todo.class);



        assertThat(ReturnedTodo.getItem(), equalTo(todo.getItem()));
       /* Todo ReturnedTodo= response.body().as(Todo.class);
        assertThat(response.statusCode(),equalTo(200));
        assertThat(ReturnedTodo.getItem(),equalTo("learn Appium"));*/
        //.statusCode(200).body("item",equalTo("learn Appium"));
    }
    @Story("Should Be Able To delete Todo")
    @Test(description = "Should Be Able To delete Todo")
    public void ShouldBeAbleTodeleteTodo(){

 //String TaskId="6a4a972e5be5ca001550e656";
 //String Token="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjZhNDk0YmJkZmVhNTU2MDAxNThmMDAyOCIsImZpcnN0TmFtZSI6IkFudG9uaW91cyIsImxhc3ROYW1lIjoiTWFnZHkiLCJpYXQiOjE3ODMxODg0MTN9.vii_z2flj-AiFxQO0rsTLwGAJzziMe-9IndV3Lp8wV8";
Todo todo=TodoSteps.GenerateTodo();
String Token=UserSteps.GetToken();
        String TaskId=TodoSteps.GetTodoID(todo,Token);

        Response response = TodoApi.deleteTodo(Token, TaskId);
        System.out.println(response.asPrettyString());
      /*  Response response=given().baseUri("https://todo.qacart.com").header("Content-Type"
                        ,"application/json").auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjZhNDk0YmJkZmVhNTU2MDAxNThmMDAyOCIsImZpcnN0TmFtZSI6IkFudG9uaW91cyIsImxhc3ROYW1lIjoiTWFnZHkiLCJpYXQiOjE3ODMxODg0MTN9.vii_z2flj-AiFxQO0rsTLwGAJzziMe-9IndV3Lp8wV8")
                .when().delete("/api/v1/tasks/6a4ac0325be5ca001550e8d5")

                .then().log().all().extract().response();*/
        Todo ReturnedTodo= response.body().as(Todo.class);

        assertThat(response.statusCode(),equalTo(200));
        assertThat(ReturnedTodo.getItem(), equalTo(todo.getItem()));
        assertThat(ReturnedTodo.getCompleted(), equalTo(todo.getCompleted()));;
        assertThat(ReturnedTodo.getCompleted(),equalTo(false));
        //.statusCode(200).body("item",equalTo("learn Appium"));


    }
    }

