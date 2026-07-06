package com.qacart.todo.Modules;

import java.util.List;

public class GetTodoResponse {


        private List<Todo> tasks;

        public List<Todo> getTasks() {
            return tasks;
        }

        public void setTasks(List<Todo> tasks) {
            this.tasks = tasks;
        }
    }

