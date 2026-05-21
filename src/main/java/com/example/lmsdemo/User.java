package com.example.lmsdemo;

public abstract class User {
    protected String userId;
    protected String name;
    protected String password;
    protected String userType;

    public User(String userId, String name, String password, String userType) {
        this.userId = userId;
        this.name = name;
        this.password = password;
        this.userType = userType;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getPassword() { return password; }
    public String getUserType() { return userType; }
}