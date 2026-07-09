package com.example.taskmate.model;

public class User {

    private String id;

    private String nama;

    private String email;

    public User(String id, String nama, String email) {

        this.id = id;
        this.nama = nama;
        this.email = email;

    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return email;
    }

}