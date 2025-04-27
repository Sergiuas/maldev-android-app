package com.example.proiectandroid2025.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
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

import java.util.ArrayList;
import java.util.List;

public class UserListActivity extends AppCompatActivity {

    public static final int REQUEST_ADD_EDIT = 1;
    private ListView listView;
    private Button buttonAddUser;
    private ArrayAdapter<String> adapter;
    private List<String> userNames = new ArrayList<>();
    private List<UserResponse> users = new ArrayList<>();
    private UserRepository userRepo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layout_user_list), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar_user_list);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }toolbar.setNavigationOnClickListener(v -> finish());

        listView      = findViewById(R.id.listViewUsers);
        buttonAddUser = findViewById(R.id.buttonAddUser);

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                userNames
        );
        listView.setAdapter(adapter);

        buttonAddUser.setOnClickListener(v -> {
            Intent i = new Intent(UserListActivity.this, AddUserActivity.class);
            startActivityForResult(i, REQUEST_ADD_EDIT);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            UserResponse u = users.get(position);
            Intent i = new Intent(this, AddUserActivity.class);
            i.putExtra("id",    u.getId());
            i.putExtra("username",   u.getUsername());
            i.putExtra("age",        u.getAge());
            i.putExtra("tip_user",  u.getTip_user());
            startActivityForResult(i, REQUEST_ADD_EDIT);
        });

        userRepo = new UserRepository();
        loadUsers();
    }

    private void loadUsers() {
        userRepo.fetchUsers(new UserRepository.UsersCallback() {
            @Override
            public void onSuccess(List<UserResponse> result) {
                users = result;
                List<String> names = new ArrayList<>();
                for (UserResponse u : result) {
                    names.add(u.getUsername());
                }
                runOnUiThread(() -> {
                    userNames.clear();
                    userNames.addAll(names);
                    adapter.notifyDataSetChanged();
                });
            }
            @Override
            public void onError(Throwable t) {
                runOnUiThread(() ->
                        Toast.makeText(
                                UserListActivity.this,
                                "Error loading users: " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show()
                );
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_ADD_EDIT && resultCode == RESULT_OK) {
            loadUsers();
        }
    }
}