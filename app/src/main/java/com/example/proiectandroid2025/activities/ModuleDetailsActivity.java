package com.example.proiectandroid2025.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proiectandroid2025.R;
import com.example.proiectandroid2025.models.Module;
import com.google.android.material.appbar.MaterialToolbar;

public class ModuleDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_module_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layout_module_detail), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialToolbar toolbar = findViewById(R.id.toolbar_module);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        Module module = getIntent().getParcelableExtra("module");
        if (module == null) {
            finish();
            return;
        }

        TextView tvTitle   = findViewById(R.id.textViewModuleTitle);
        TextView tvContent = findViewById(R.id.textViewModuleContent);
        TextView tvCode    = findViewById(R.id.textViewCodeSnippet);

        tvTitle  .setText(module.getTitle());
        tvContent.setText(module.getContent());
        tvCode   .setText(module.getCode());
    }
}