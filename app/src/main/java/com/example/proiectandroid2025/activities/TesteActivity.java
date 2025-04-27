package com.example.proiectandroid2025.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proiectandroid2025.R;
import com.example.proiectandroid2025.adapters.TestListAdapter;
import com.example.proiectandroid2025.data.AppDatabase;
import com.example.proiectandroid2025.data.TestDao;
import com.example.proiectandroid2025.models.Module;
import com.example.proiectandroid2025.models.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class TesteActivity extends AppCompatActivity {

    private TestListAdapter testListAdapter;
    private TestDao         testDao;
    private List<Test>      tests    = new ArrayList<>();
    private ListView        listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_teste);
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.layout_tests),
                (v, insets) -> {
                    Insets sb = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(sb.left, sb.top, sb.right, sb.bottom);
                    return insets;
                }
        );

        Toolbar toolbar = findViewById(R.id.toolbar_tests);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        listView = findViewById(R.id.listViewQuizzes);
        testDao  = AppDatabase.getDatabase(this).testDao();

        testListAdapter = new TestListAdapter(this, tests);
        listView.setAdapter(testListAdapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Test test = tests.get(position);
            Intent intent = new Intent(TesteActivity.this, TestDetailsActivity.class);
            intent.putExtra("test", test);
            startActivity(intent);
        });

        loadTestsFromDb();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTestsFromDb();
    }

    private void loadTestsFromDb() {
        Executors.newSingleThreadExecutor().execute(() -> {
            final List<Test> fresh = testDao.getTests();
            runOnUiThread(() -> {
                tests.clear();
                tests.addAll(fresh);
                testListAdapter.notifyDataSetChanged();
            });
        });
    }
}
