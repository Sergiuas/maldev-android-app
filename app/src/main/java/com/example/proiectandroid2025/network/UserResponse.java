package com.example.proiectandroid2025.network;

import com.google.gson.annotations.SerializedName;

public class UserResponse {

    @SerializedName("id")
    private int id;

    @SerializedName("username")
    private String username;

    @SerializedName("age")
    private int age;

    @SerializedName("tip_user")
    private String tip_user;

    public UserResponse() {}

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getAge() {
        return age;
    }

    public String getTip_user() {
        return tip_user;
    }
}
