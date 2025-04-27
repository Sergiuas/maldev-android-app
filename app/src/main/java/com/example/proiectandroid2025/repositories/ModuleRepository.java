package com.example.proiectandroid2025.repositories;

import androidx.lifecycle.LiveData;

import com.example.proiectandroid2025.data.ModuleDao;
import com.example.proiectandroid2025.models.Module;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ModuleRepository {
    private final ModuleDao dao;
    private final Executor ioExecutor = Executors.newSingleThreadExecutor();

    public ModuleRepository(ModuleDao dao) {
        this.dao = dao;
    }

    public List<Module> getModules() {
        return dao.getModules();
    }

    public void insert(final Module module) {
        ioExecutor.execute(() -> dao.insert(module));
    }

    public void delete(final Module module) {
        ioExecutor.execute(() -> dao.delete(module));
    }
}
