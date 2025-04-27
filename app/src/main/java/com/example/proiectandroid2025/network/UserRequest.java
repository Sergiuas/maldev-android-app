package com.example.proiectandroid2025.network;

public class UserRequest {
    private String username;
    private int age;
    private String tip_user;
    private String password;

    public UserRequest(String username, int age, String tip_user, String password) {
        this.username = username;
        this.age = age;
        this.tip_user = tip_user;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getTip_user() {
        return tip_user;
    }

    public void setTip_user(String tip_user) {
        this.tip_user = tip_user;
    }
}
