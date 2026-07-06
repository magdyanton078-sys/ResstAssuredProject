package com.qacart.todo.Steps;

import com.github.javafaker.Faker;
import com.qacart.todo.Apis.UserApi;
import com.qacart.todo.Modules.User;
import io.restassured.response.Response;


public class UserSteps {
    public  static User GenerateUser(){
        Faker faker=new Faker();
        String firstName=faker.name().firstName();
        String lastName=faker.name().lastName();
        String email=faker.internet().emailAddress();
        String password=faker.internet().password();
        return  new User(firstName,lastName,email,password);

    }
    public  static User getregisterUser(){
        User user=GenerateUser();
        UserApi.register(user);
        return user;




    }
    public  static String  GetToken(){
        User user=GenerateUser();
        Response response=  UserApi.register(user);
        return  response.body().path("access_token");


    }







}

