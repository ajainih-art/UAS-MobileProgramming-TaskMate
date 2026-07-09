package com.example.taskmate.api;

public class ApiConfig {

    public static final String BASE_URL = "http://10.0.2.2/taskmate_api/";

    public static final String LOGIN = BASE_URL + "auth/login.php";
    public static final String REGISTER = BASE_URL + "auth/register.php";

    public static final String GET_TASK = BASE_URL + "tasks/get_tasks.php";
    public static final String ADD_TASK = BASE_URL + "tasks/add_task.php";
    public static final String UPDATE_TASK = BASE_URL + "tasks/update_task.php";
    public static final String DELETE_TASK = BASE_URL + "tasks/delete_task.php";
    public static final String UPDATE_STATUS = BASE_URL + "tasks/update_status.php";

}