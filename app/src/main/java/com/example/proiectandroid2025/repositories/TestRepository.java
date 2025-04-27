package com.example.proiectandroid2025.repositories;

import com.example.proiectandroid2025.data.TestDao;
import com.example.proiectandroid2025.models.Test;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class TestRepository {
    private final TestDao dao;
    private final Executor ioExecutor = Executors.newSingleThreadExecutor();

    public TestRepository(TestDao dao) {
        this.dao = dao;
    }

    public List<Test> getTests(){
        return dao.getTests();
    }

    public void insert(final Test test) {
        ioExecutor.execute(() -> dao.insert(test));
    }

    public void update(final Test test) {
        ioExecutor.execute(() -> dao.update(test));
    }

    public void delete(final Test test) {
        ioExecutor.execute(() -> dao.delete(test));
    }
}
