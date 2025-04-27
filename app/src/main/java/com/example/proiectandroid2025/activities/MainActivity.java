package com.example.proiectandroid2025.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proiectandroid2025.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME     = "login_prefs";
    private static final String KEY_ROLE = "saved_role";

    private SharedPreferences prefs;

    Button buttonModules;
    Button buttonStatistics;
    Button buttonTests;
    Button buttonManageUsers;

    Button buttonMap;
    FloatingActionButton buttonSettings;
    FloatingActionButton buttonLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        buttonModules      = findViewById(R.id.buttonModules);
        buttonStatistics   = findViewById(R.id.buttonStatistics);
        buttonTests        = findViewById(R.id.buttonTests);
        buttonManageUsers  = findViewById(R.id.buttonManageUsers);
        buttonSettings     = findViewById(R.id.fabSettings);
        buttonLogout    = findViewById(R.id.fabLogout);
        buttonMap = findViewById(R.id.buttonMap);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String role = prefs.getString(KEY_ROLE, "");

        if ("admin".equals(role)) {
            buttonManageUsers.setVisibility(View.VISIBLE);
        } else {
            buttonManageUsers.setVisibility(View.GONE);
        }

        buttonMap.setOnClickListener(v ->
            openActivity(MapActivity.class)
        );

        buttonModules.setOnClickListener(v ->
                openActivity(ModulesActivity.class)
        );

        buttonStatistics.setOnClickListener(v ->
                openActivity(StatisticsActivity.class)
        );

        buttonTests.setOnClickListener(v ->
                openActivity(TesteActivity.class)
        );

        buttonManageUsers.setOnClickListener(v ->
                openActivity(UserListActivity.class)
        );

        buttonSettings.setOnClickListener(v ->
                openActivity(SettingsActivity.class)
        );

        buttonLogout.setOnClickListener(v -> {
            prefs.edit().clear().apply();
            openActivity(LoginActivity.class);
            finish();
        });

    }

    private void openActivity(Class<?> cls) {
        Intent i = new Intent(MainActivity.this, cls);
        startActivity(i);
    }
}