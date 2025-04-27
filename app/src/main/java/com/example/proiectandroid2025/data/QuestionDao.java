package com.example.proiectandroid2025.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.proiectandroid2025.models.Question;

import java.util.List;

@Dao
public interface QuestionDao {
    @Query("SELECT * FROM questions")
    List<Question> getQuestions();

    @Query("SELECT * FROM questions where test_id= :id")
    List<Question> getQuestionsFromTest(int id);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insert(Question question);

    @Update
    void update(Question question);

    @Delete
    void delete(Question question);
}
