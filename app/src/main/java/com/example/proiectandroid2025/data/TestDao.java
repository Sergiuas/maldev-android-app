package com.example.proiectandroid2025.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.proiectandroid2025.models.Test;

import java.util.List;

@Dao
public interface TestDao {
    @Query("SELECT * FROM tests ORDER BY score")
    List<Test> getTests();

    @Insert(onConflict = OnConflictStrategy.IGNORE) // REPLACE
    void insert(Test test);

    @Update
    void update(Test test);
    @Delete
    void delete(Test test);
}
