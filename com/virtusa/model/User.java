package com.virtusa.model;

public class User {

    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String uname, String pass) {
        return username.equals(uname) && password.equals(pass);
    }
}