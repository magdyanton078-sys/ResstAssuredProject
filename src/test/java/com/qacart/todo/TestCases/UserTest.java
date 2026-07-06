package com.qacart.todo.TestCases;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

import com.qacart.todo.Apis.UserApi;
import com.qacart.todo.Data.Errors;
import com.qacart.todo.Modules.Error;
import com.qacart.todo.Modules.User;
import com.qacart.todo.Steps.UserSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.hamcrest.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@Feature("User Feature")
public class UserTest {
    @Story("Should Be Able To Register")
    @Test(description ="Should Be Able To Register")
    public void ShouldBeAbleToRegister(){
      User user=  UserSteps.GenerateUser();

      //  User user=new User("Antonious","magdy","a9aantonMagdy399@gmail.com","10101010");
     /*   HashMap<String,String>Body=new HashMap<>();
                Body.put("firstName","Antonious");
                Body.put("lastName","Magdy");
                Body.put("email","a4aantonMagdy399@gmail.com");
                Body.put("password","10101010");*/
     /* Response response= given().baseUri("https://todo.qacart.com").body(user).header("Content-Type"
                        ,"application/json")
                .when().post("/api/v1/users/register")
                .then().log().all().extract().response();*/
        Response response=  UserApi.register(user);

      User returnedUser=response.body().as(User.class);

        assertThat(response.getStatusCode(), equalTo(201));
        assertThat(returnedUser.getFirstName(), equalTo(user.getFirstName()));




       // .statusCode(201).body("firstName",equalTo("Antonious"));
    }
    @Story("Should Not Be Able To Register With The SameEmail")
    @Test(description = "Should Not Be Able To Register With The SameEmail")
    public  void ShouldNotBeAbleToRegisterWithTheSameEmail(){
        User user=UserSteps.getregisterUser();
      //  User user=new User("Antonious","magdy","a9aantonMagdy399@gmail.com","10101010");

        /*HashMap<String,String>Body=new HashMap<>();
        Body.put("firstName","Antonious");
        Body.put("lastName","Magdy");
        Body.put("email","aaantonMagdy399@gmail.com");
        Body.put("password","10101010");*/
     Response response=  UserApi.register(user);
            /*given().baseUri("https://todo.qacart.com").body(user).header("Content-Type"
                        ,"application/json")
                .when().post("/api/v1/users/register")
                .then().log().all().extract().response();*/

        Error returnederror=response.body().as(Error.class);


    assertThat(response.statusCode(),equalTo(400));
    assertThat(returnederror.getMessage(),equalTo(Errors.Email_is_already_Registered));
                //.statusCode(400).body("message",equalTo("Email is already exists in the Database"));
    }
    @Story("Should Be Able To Login With The Same Email")
    @Test(description = "Should Be Able To Login With The Same Email")
    public  void ShouldBeAbleToLoginWithTheSameEmail(){
        //User user=new User("a9aantonMagdy399@gmail.com","10101010");
User user=UserSteps.getregisterUser();
User LoginData=new User(user.getEmail(), user.getPassword());
      /*  HashMap<String,String>Body=new HashMap<>();

        Body.put("email","aaantonMagdy399@gmail.com");
        Body.put("password","10101010");*/
  Response response= UserApi.login(LoginData);
          /*     given().baseUri("https://todo.qacart.com").body(user).header("Content-Type"
                        ,"application/json")
                .when().post("/api/v1/users/login")
                .then().log().all().extract().response();*/

        User returnedUser=response.body().as(User.class);

  assertThat(response.statusCode(),equalTo(200));
  assertThat(returnedUser.getAccesstoken(),not(equalTo(null)));
          //.statusCode(200).body("access_token",not(equalTo(null)));
    }
    @Story("Should Not Be Able To Login With The SameEmail")
    @Test(description = "Should Not Be Able To Login With The SameEmail")
    public  void ShouldNotBeAbleToLoginWithTheSameEmail(){

       HashMap<String,String>Body=new HashMap<>();

        Body.put("email","aaantonMagdy399@gmail.com");
        Body.put("password","00101010");
      Response response=
              given().baseUri("https://todo.qacart.com").body(Body).header("Content-Type"
                        ,"application/json")
                .when().post("/api/v1/users/login")
                .then().log().all().extract().response();

      assertThat(response.statusCode(),equalTo(401));
      assertThat(response.path("message"),equalTo(Errors.Email_Or_Password_is_Wrong));


                //.statusCode(401).body("message",equalTo("The email and password combination is not correct, please fill a correct email and password"));
    }

    }

