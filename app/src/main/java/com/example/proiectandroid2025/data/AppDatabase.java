package com.example.proiectandroid2025.data;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.proiectandroid2025.models.Module;
import com.example.proiectandroid2025.models.Question;
import com.example.proiectandroid2025.models.Test;

import java.util.List;
import java.util.concurrent.Executors;

@Database(entities = { Module.class, Test.class, Question.class }, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract ModuleDao moduleDao();

    public abstract TestDao testDao();
    public abstract QuestionDao questionDao();

    public static AppDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "data.db")
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .addCallback(new Callback() {
                        @Override
                        public void onCreate(@NonNull SupportSQLiteDatabase db) {
                            super.onCreate(db);

                            Executors.newSingleThreadExecutor().execute(() -> {
                                ModuleDao dao = INSTANCE.moduleDao();
                                TestDao testDao = INSTANCE.testDao();
                                QuestionDao questionDao = INSTANCE.questionDao();

                                dao.insert(new Module(
                                        0,
                                        "Code Injection Basics",
                                        "Overview of code injection: DLL injection, reflective loading, process hollowing.",
                                        "public static void main(String[] args) {\n" +
                                                "    // simple code injection example\n" +
                                                "}",
                                        false,
                                        "easy"
                                ));

                                dao.insert(new Module(
                                        0,
                                        "DLL Search Order Hijacking",
                                        "How Windows locates DLLs and how to hijack that search order.",
                                        "HMODULE h = LoadLibrary(\"malicious.dll\");",
                                        false,
                                        "medium"
                                ));

                                dao.insert(new Module(
                                        0,
                                        "Process Hollowing",
                                        "Spawn a benign process in suspended state, unmap its image, and overwrite with malicious code.",
                                        "NtUnmapViewOfSection(hProcess, baseAddress);",
                                        false,
                                        "hard"
                                ));

                                dao.insert(new Module(
                                        0,
                                        "Reflective DLL Loading",
                                        "Loading a DLL from memory without touching disk.",
                                        "ReflectiveLoader( dllBuffer, dllSize );",
                                        false,
                                        "hard"
                                ));

                                dao.insert(new Module(
                                        0,
                                        "API Hooking Techniques",
                                        "Inline hooks vs. import address table (IAT) hooks.",
                                        "WriteProcessMemory(hProc, targetAddr, patchBytes, patchLen, NULL);",
                                        false,
                                        "medium"
                                ));

                                dao.insert(new Module(
                                        0,
                                        "Heap Spraying",
                                        "Flooding the heap with shellcode to increase reliability of exploitation.",
                                        "for(int i=0; i<10000; i++) alloc(bufferSize);",
                                        false,
                                        "medium"
                                ));

                                testDao.insert(new Test(
                                        0,
                                        "Code Injection Basics Test",
                                        4,
                                        0
                                ));
                                testDao.insert(new Test(
                                        0,
                                        "DLL Search Order Hijacking Test",
                                        4,
                                        0
                                ));
                                testDao.insert(new Test(
                                        0,
                                        "Process Hollowing Test",
                                        4,
                                        0
                                ));
                                testDao.insert(new Test(
                                        0,
                                        "Reflective DLL Loading Test",
                                        4,
                                        0
                                ));
                                testDao.insert(new Test(
                                        0,
                                        "API Hooking Techniques Test",
                                        4,
                                        0
                                ));
                                testDao.insert(new Test(
                                        0,
                                        "Heap Spraying Test",
                                        4,
                                        0
                                ));
                                testDao.insert(new Test(
                                        0,
                                        "Persistence Mechanisms Test",
                                        4,
                                        0
                                ));

                                List<Test> tests = testDao.getTests();
                                for (Test t : tests) {
                                    int tid = t.getId();

                                    // Q1
                                    questionDao.insert(new Question(
                                            0,
                                            tid,
                                            "What is the primary goal of " + t.getTitle() + "?",
                                            "To understand its fundamentals",
                                            "To exploit it directly",
                                            "To avoid it entirely",
                                            "To understand its fundamentals"
                                    ));

                                    // Q2
                                    questionDao.insert(new Question(
                                            0,
                                            tid,
                                            "Which technique is most associated with this topic?",
                                            "Option A example",
                                            "Option B example",
                                            "Option C example",
                                            "Option A example"
                                    ));

                                    // Q3
                                    questionDao.insert(new Question(
                                            0,
                                            tid,
                                            "What API or function is commonly used here?",
                                            "FunctionOne()",
                                            "FunctionTwo()",
                                            "FunctionThree()",
                                            "FunctionOne()"
                                    ));

                                    // Q4
                                    questionDao.insert(new Question(
                                            0,
                                            tid,
                                            "Which countermeasure helps defend against it?",
                                            "Use fully‑qualified paths",
                                            "Disable authentication",
                                            "Increase thread count",
                                            "Use fully‑qualified paths"
                                    ));
                                }
                            });
                        }
                    })
                    .build();
        }
        return INSTANCE;
    }
}
