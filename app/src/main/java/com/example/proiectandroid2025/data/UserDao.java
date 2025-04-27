package com.example.proiectandroid2025.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.proiectandroid2025.models.User;

import java.util.List;

@Dao
public interface UserDao {
    @Query("SELECT * FROM User where username= :username and password= :password")
    User getUser(String username, String password);

    @Insert
    void insert(User user);

    @Update
    void update(User user);

    @Delete
    void delete(User user);

    @Query("SELECT * FROM User")
    List<User> getUsers();

    @Query("SELECT * FROM User where id= :id")
    User findByID(int id);

}
