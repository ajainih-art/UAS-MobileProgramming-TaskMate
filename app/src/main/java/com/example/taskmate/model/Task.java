package com.example.taskmate.model;

public class Task {

    private String id;
    private String user_id;
    private String judul;
    private String deskripsi;
    private String deadline;
    private String status;

    public Task(String id, String user_id, String judul, String deskripsi,
                String deadline, String status) {

        this.id = id;
        this.user_id = user_id;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.deadline = deadline;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getUser_id() {
        return user_id;
    }

    public String getJudul() {
        return judul;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getDeadline() {
        return deadline;
    }

    public String getStatus() {
        return status;
    }
}