package com.qacart.todo.Modules;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
@JsonInclude(JsonInclude.Include.NON_NULL)

public class Todo {
    @JsonProperty("isCompleted")
    private Boolean isCompleted;
    @JsonProperty("_id")
    private String id;
    private String item;
    private String createdAt;
    @JsonProperty("__v")
    private String __v;

   public Todo(Boolean isCompleted,String item){
       this.isCompleted=isCompleted;
       this.item=item;
   }
    public Todo(String item){

        this.item=item;
    }
    @JsonProperty("_id")
    public String getId() {
        return id;
    }
    @JsonProperty("_id")
    public void setId(String id) {
        this.id = id;
    }
    @JsonProperty("isCompleted")
    public Boolean getCompleted() {
        return isCompleted;
    }
    @JsonProperty("isCompleted")
    public void setCompleted(Boolean completed) {
        isCompleted = completed;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
    @JsonProperty("__v")
    public String get__v() {
        return __v;
    }
    @JsonProperty("__v")
    public void set__v(String __v) {
        this.__v = __v;
    }



        @JsonProperty("userID")
        private String userID;

        public String getUserID() {
            return userID;
        }

        public void setUserID(String userID) {
            this.userID = userID;
        }
    public Todo() {
    }
    }
