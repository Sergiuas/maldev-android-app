package com.example.proiectandroid2025.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proiectandroid2025.R;
import com.example.proiectandroid2025.data.AppDatabase;
import com.example.proiectandroid2025.models.Module;
import com.example.proiectandroid2025.models.Test;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class StatisticsActivity extends AppCompatActivity {
    private PieChart pieChartModules;
    private BarChart barChartTests;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_statistics);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layout_statistics), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar_statistics);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        pieChartModules = findViewById(R.id.pieChartModules);
        barChartTests   = findViewById(R.id.barChartTests);

        loadAndDisplayStats();
    }

    private void loadAndDisplayStats() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<Module> modules = AppDatabase
                    .getDatabase(this)
                    .moduleDao()
                    .getModules();
            long studiedCount = modules.stream()
                    .filter(module -> module.isLearned())
                    .count();
            long totalCount   = modules.size();

            List<Test> tests = AppDatabase
                    .getDatabase(this)
                    .testDao()
                    .getTests();

            runOnUiThread(() -> {
                setupPieChart(studiedCount, totalCount);
                setupBarChart(tests);
            });
        });
    }

    private void setupPieChart(long studied, long total) {
        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(studied, "Studied"));
        entries.add(new PieEntry(total - studied, "Remaining"));

        PieDataSet ds = new PieDataSet(entries, "");
        ds.setSliceSpace(2f);
        ds.setValueTextSize(12f);

        PieData data = new PieData(ds);
        pieChartModules.setData(data);
        pieChartModules.setUsePercentValues(true);
        Description desc = new Description();
        desc.setText("");
        pieChartModules.setDescription(desc);
        pieChartModules.animateY(1000);
        pieChartModules.invalidate();
    }

    private void setupBarChart(List<Test> tests) {
        if (tests.isEmpty()) return;

        int minScore = Integer.MAX_VALUE;
        int maxScore = Integer.MIN_VALUE;
        for (Test t : tests) {
            int s = t.getScore();
            minScore = Math.min(minScore, s);
            maxScore = Math.max(maxScore, s);
        }

        List<BarEntry> entries = new ArrayList<>();
        List<String> labels = new ArrayList<>();
        for (int score = minScore; score <= maxScore; score++) {
            int count = 0;
            for (Test t : tests) {
                if (t.getScore() == score) count++;
            }
            entries.add(new BarEntry(score - minScore, count));
            labels.add(String.valueOf(score));
        }

        BarDataSet ds = new BarDataSet(entries, "Number of Tests");
        ds.setValueTextSize(12f);

        BarData data = new BarData(ds);
        barChartTests.setData(data);

        XAxis xAxis = barChartTests.getXAxis();
        xAxis.setGranularity(1f);
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);

        barChartTests.getAxisRight().setEnabled(false);
        barChartTests.getDescription().setEnabled(false);
        barChartTests.animateY(1000);
        barChartTests.invalidate();
    }
}