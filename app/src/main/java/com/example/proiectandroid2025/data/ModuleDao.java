package com.example.proiectandroid2025.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;
import com.example.proiectandroid2025.models.Module;
import java.util.List;


@Dao
public interface ModuleDao {
    @Query("SELECT * FROM modules ORDER BY title")
    List<Module> getModules();

    @Insert(onConflict = OnConflictStrategy.IGNORE) // REPLACE
    void insert(Module module);

    @Update
    void update(Module module);
    @Delete
    void delete(Module module);
}
