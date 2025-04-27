package com.example.proiectandroid2025.repositories;

import com.example.proiectandroid2025.data.QuestionDao;
import com.example.proiectandroid2025.models.Question;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class QuestionRepository {
    private final QuestionDao dao;
    private final Executor ioExecutor = Executors.newSingleThreadExecutor();

    public QuestionRepository(QuestionDao dao) {
        this.dao = dao;
    }

    public List<Question> getQuestions() {
        return dao.getQuestions();
    }

    public List<Question> getQuestionsFromTest(int id){
        return dao.getQuestionsFromTest(id);
    }

    public void insert(final Question question) {
        ioExecutor.execute(() -> dao.insert(question));

    }

    public void delete(final Question question) {
        ioExecutor.execute(() -> dao.delete(question));
    }

}
