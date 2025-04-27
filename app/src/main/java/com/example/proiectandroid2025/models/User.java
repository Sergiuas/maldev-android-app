package com.example.proiectandroid2025.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

import java.io.Serializable;

@Entity
public class User implements Serializable {

    @PrimaryKey(autoGenerate = true)
    @NotNull
    private int id;
    private String username;
    private String password;
    private int age;
    private String tip_user;

    public User(String username, String password, int age, String tip_user) {
        this.username = username;
        this.password = password;
        this.age = age;
        this.tip_user = tip_user;
    }

    @NotNull
    public int getId() {
        return id;
    }

    public void setId(@NotNull int id) {
        this.id = id;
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

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", age=" + age +
                ", tip_user='" + tip_user + '\'' +
                '}';
    }
}
