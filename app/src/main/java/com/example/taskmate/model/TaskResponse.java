package com.example.taskmate.model;

import java.util.List;

public class TaskResponse {

    private boolean success;
    private List<Task> tasks;

    public boolean isSuccess() {
        return success;
    }

    public List<Task> getTasks() {
        return tasks;
    }
}