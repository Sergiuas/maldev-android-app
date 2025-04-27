package com.example.proiectandroid2025.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proiectandroid2025.R;
import com.example.proiectandroid2025.network.UserResponse;
import com.example.proiectandroid2025.repositories.UserRepository;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private static final String PREFS_NAME     = "login_prefs";
    private static final String KEY_REMEMBER   = "remember_me";
    private static final String KEY_USERNAME   = "saved_username";
    private static final String KEY_ROLE = "saved_role";
    private static final String KEY_DARK_MODE = "dark_mode";
    private static final String PREFS_NAME_SETTINGS    = "settings_prefs";



    private EditText editTextUsername;
    private EditText editTextPassword;
    private CheckBox checkBoxRememberMe;
    private Button buttonLogin;

    private UserRepository userRepository;

    private SharedPreferences prefs;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        prefs = getSharedPreferences(PREFS_NAME_SETTINGS, MODE_PRIVATE);
        boolean darkMode = prefs.getBoolean(KEY_DARK_MODE, true);
        AppCompatDelegate.setDefaultNightMode(
                darkMode
                        ? AppCompatDelegate.MODE_NIGHT_YES
                        : AppCompatDelegate.MODE_NIGHT_NO
        );

        Toolbar toolbar = findViewById(R.id.toolbar_login);
        setSupportActionBar(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layout_login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        checkBoxRememberMe = findViewById(R.id.checkboxRememberMe);
        buttonLogin = findViewById(R.id.buttonLogin);

        userRepository = new UserRepository();

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean remember = prefs.getBoolean(KEY_REMEMBER, false);
        checkBoxRememberMe.setChecked(remember);
        if (remember) {
            String savedUser = prefs.getString(KEY_USERNAME, "");
            editTextUsername.setText(savedUser);
        }

        buttonLogin.setOnClickListener(v -> {
            String u = editTextUsername.getText().toString().trim();
            String p = editTextPassword.getText().toString().trim();
            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Please fill both fields", Toast.LENGTH_SHORT).show();
                return;
            }

            userRepository.login(u, p, new UserRepository.LoginCallback() {
                @Override
                public void onSuccess(UserResponse user) {
                    runOnUiThread(() -> {
                        SharedPreferences.Editor editor = prefs.edit();
                        if (checkBoxRememberMe.isChecked()) {
                            editor.putBoolean(KEY_REMEMBER, true);
                        } else {
                            editor.clear();
                        }

                        editor.putString(KEY_USERNAME, u);
                        editor.putString(KEY_ROLE, user.getTip_user());
                        editor.apply();

                        Toast.makeText(
                                LoginActivity.this,
                                "Welcome, " + user.getUsername(),
                                Toast.LENGTH_SHORT
                        ).show();

                        startActivity(new Intent(LoginActivity.this, MainActivity.class));
                        finish();
                    });
                }

                @Override
                public void onError(Throwable t) {
                    runOnUiThread(() -> Toast.makeText(
                            LoginActivity.this,
                            "Login error: " + t.getMessage(),
                            Toast.LENGTH_SHORT
                    ).show());
                }
            });
        });
    }
}