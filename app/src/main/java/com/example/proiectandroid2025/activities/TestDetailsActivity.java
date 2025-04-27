package com.example.proiectandroid2025.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proiectandroid2025.R;
import com.example.proiectandroid2025.adapters.QuestionListAdapter;
import com.example.proiectandroid2025.data.AppDatabase;
import com.example.proiectandroid2025.models.Question;
import com.example.proiectandroid2025.models.Test;
import com.example.proiectandroid2025.repositories.QuestionRepository;
import com.example.proiectandroid2025.repositories.TestRepository;

import java.util.List;
import java.util.concurrent.Executors;

public class TestDetailsActivity extends AppCompatActivity {

    private TextView tvQuizTitle;
    private ListView listViewQuestions;
    private Button buttonSubmit;

    private QuestionListAdapter adapter;
    private QuestionRepository questionRepo;
    private TestRepository testRepo;
    private Test test;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_test_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layout_test_details), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar_test_details);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        tvQuizTitle       = findViewById(R.id.textViewQuizTitle);
        listViewQuestions = findViewById(R.id.listViewQuestions);
        buttonSubmit      = findViewById(R.id.buttonSubmit);

        Test test = getIntent().getParcelableExtra("test");
        if (test == null) {
            Toast.makeText(this, "No quiz data!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvQuizTitle.setText(test.getTitle());

        questionRepo = new QuestionRepository(
                AppDatabase.getDatabase(this).questionDao()
        );
        testRepo = new TestRepository(
                AppDatabase.getDatabase(this).testDao()
        );

        Executors.newSingleThreadExecutor().execute(() -> {
            List<Question> questions =
                    questionRepo.getQuestionsFromTest(test.getId());
            runOnUiThread(() -> {
                adapter = new QuestionListAdapter(this, questions);
                listViewQuestions.setAdapter(adapter);
            });
        });

        buttonSubmit.setOnClickListener(v -> {
            int score = adapter.computeScore();
            test.setScore(score);
            testRepo.update(test);

            new AlertDialog.Builder(this)
                    .setTitle("You scored " + score + " / " + adapter.getCount())
                    .setMessage("What would you like to do next?")
                    .setPositiveButton("See Test", (dialog, which) -> {
                        adapter.setShowResults(true);
                        dialog.dismiss();
                    })
                    .setNegativeButton("Go Back", (dialog, which) -> {
                        dialog.dismiss();
                        finish();
                    })
                    .setCancelable(false)
                    .show();
        });
    }



}