package com.qacart.todo.Steps;

import com.github.javafaker.Faker;
import com.qacart.todo.Apis.TodoApi;
import com.qacart.todo.Modules.Todo;
import com.qacart.todo.Modules.User;
import io.restassured.response.Response;
import org.mozilla.javascript.Token;

public class TodoSteps {
    public  static Todo GenerateTodo(){
        Faker faker=new Faker();
   String item=faker.book().title();
   Boolean isCompleted=false;
        return new Todo(isCompleted,item);

    }
    public static String GetTodoID(Todo todo, String token) {

        Response response = TodoApi.addtodo(todo, token);

        return response.path("_id");
    }
}
