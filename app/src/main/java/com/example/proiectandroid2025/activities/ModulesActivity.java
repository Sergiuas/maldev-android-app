package com.example.proiectandroid2025.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proiectandroid2025.R;
import com.example.proiectandroid2025.adapters.ModuleListAdapter;
import com.example.proiectandroid2025.data.AppDatabase;
import com.example.proiectandroid2025.data.ModuleDao;
import com.example.proiectandroid2025.models.Module;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

public class ModulesActivity extends AppCompatActivity {

    private ModuleListAdapter moduleListAdapter;
    private ModuleDao moduleDao;
    private List<Module> allModules     = new ArrayList<>();
    private List<Module> filteredModules= new ArrayList<>();
    private Chip chipEasy, chipMedium, chipHard;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_modules);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layout_modules), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar_modules);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        chipEasy   = findViewById(R.id.chipEasy);
        chipMedium = findViewById(R.id.chipMedium);
        chipHard   = findViewById(R.id.chipHard);
        listView   = findViewById(R.id.listViewModules);

        moduleListAdapter = new ModuleListAdapter(this, filteredModules);
        listView.setAdapter(moduleListAdapter);

        moduleDao   = AppDatabase.getDatabase(this).moduleDao();
        allModules  = moduleDao.getModules();
        filteredModules.addAll(allModules);
        moduleListAdapter.notifyDataSetChanged();

        CompoundButton.OnCheckedChangeListener listener =
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        applyFilter();
                    }
                };

        chipEasy.setOnCheckedChangeListener(listener);
        chipMedium.setOnCheckedChangeListener(listener);
        chipHard.setOnCheckedChangeListener(listener);

        listView.setItemsCanFocus(false);
        listView.setClickable(true);

        listView.setOnItemClickListener(((parent, view, position, id) ->
        {
            Module module = filteredModules.get(position);
            Intent intent = new Intent(ModulesActivity.this, ModuleDetailsActivity.class);
            intent.putExtra("module", module);
            startActivity(intent);
        }));
    }

    private void applyFilter() {
        boolean showEasy   = chipEasy.isChecked();
        boolean showMed    = chipMedium.isChecked();
        boolean showHard   = chipHard.isChecked();

        filteredModules.clear();

        if (!showEasy && !showMed && !showHard) {
            filteredModules.addAll(allModules);
        } else {
            for (Module m : allModules) {
                String diff = m.getDifficulty().toLowerCase();
                if ((showEasy && diff.equals("easy")) ||
                        (showMed  && diff.equals("medium")) ||
                        (showHard && diff.equals("hard"))) {
                    filteredModules.add(m);
                }
            }
        }

        moduleListAdapter.notifyDataSetChanged();
    }
}