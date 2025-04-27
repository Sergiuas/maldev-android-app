package com.example.proiectandroid2025.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proiectandroid2025.R;
import com.example.proiectandroid2025.network.UserResponse;
import com.example.proiectandroid2025.repositories.UserRepository;
import com.google.android.material.slider.Slider;
import com.google.android.material.textfield.TextInputEditText;

public class AddUserActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Slider sliderAge;
    private TextView tvAgeLabel;
    private Spinner spinnerUserType;
    private Button btnSave;

    private UserRepository userRepo;
    private boolean           isEditMode = false;
    private int               userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_user);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layout_add_user), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar_add_user);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        etUsername      = findViewById(R.id.editTextUsername);
        etPassword      = findViewById(R.id.editTextPassword);
        sliderAge       = findViewById(R.id.sliderAge);
        tvAgeLabel      = findViewById(R.id.textViewAgeLabel);
        spinnerUserType = findViewById(R.id.spinnerUserType);
        btnSave         = findViewById(R.id.buttonAddUser);

        String[] types = new String[]{ "admin", "user" };
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, types);
        spinnerUserType.setAdapter(adapter);

        userRepo = new UserRepository();

        Intent in = getIntent();
        if (in.hasExtra("id")) {
            isEditMode = true;
            userId     = in.getIntExtra("id", -1);
            toolbar.setTitle("Edit User");

            etUsername.setText(in.getStringExtra("username"));
            sliderAge.setValue(in.getIntExtra("age", 18));
            tvAgeLabel.setText("Age: " + (int) sliderAge.getValue());
            String existingType = in.getStringExtra("tip_user");
            int pos = adapter.getPosition(existingType);
            if (pos >= 0) spinnerUserType.setSelection(pos);
        }

        sliderAge.addOnChangeListener((slider, value, fromUser) ->
                tvAgeLabel.setText("Age: " + (int) value)
        );
        btnSave.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString();
            int    age      = (int) sliderAge.getValue();
            String role     = (String) spinnerUserType.getSelectedItem();

            if (username.isEmpty() || password.isEmpty() || role.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            btnSave.setEnabled(false);

            if (isEditMode) {
                userRepo.updateUser(
                        userId,
                        username,
                        age,
                        role,
                        password,
                        new UserRepository.UserCallback() {
                            @Override
                            public void onSuccess(UserResponse u) {
                                runOnUiThread(() -> {
                                    Toast.makeText(
                                            AddUserActivity.this,
                                            "User updated!",
                                            Toast.LENGTH_SHORT
                                    ).show();
                                    setResult(RESULT_OK);
                                    finish();
                                });
                            }
                            @Override
                            public void onError(Throwable t) {
                                runOnUiThread(() -> {
                                    btnSave.setEnabled(true);
                                    Toast.makeText(
                                            AddUserActivity.this,
                                            "Update failed: " + t.getMessage(),
                                            Toast.LENGTH_LONG
                                    ).show();
                                });
                            }
                        }
                );
            } else {
                userRepo.createUser(
                        username,
                        age,
                        role,
                        password,
                        new UserRepository.UserCallback() {
                            @Override
                            public void onSuccess(UserResponse u) {
                                runOnUiThread(() -> {
                                    Toast.makeText(
                                            AddUserActivity.this,
                                            "User created!",
                                            Toast.LENGTH_SHORT
                                    ).show();
                                    setResult(RESULT_OK);
                                    finish();
                                });
                            }
                            @Override
                            public void onError(Throwable t) {
                                runOnUiThread(() -> {
                                    btnSave.setEnabled(true);
                                    Toast.makeText(
                                            AddUserActivity.this,
                                            "Creation failed: " + t.getMessage(),
                                            Toast.LENGTH_LONG
                                    ).show();
                                });
                            }
                        }
                );
            }
        });
    }
}