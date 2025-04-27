package com.example.proiectandroid2025.repositories;

import android.content.Context;

import com.example.proiectandroid2025.data.AppDatabase;
import com.example.proiectandroid2025.data.UserDao;
import com.example.proiectandroid2025.models.User;
import com.example.proiectandroid2025.network.APIService;
import com.example.proiectandroid2025.network.LoginRequest;
import com.example.proiectandroid2025.network.RetrofitClient;
import com.example.proiectandroid2025.network.UserRequest;
import com.example.proiectandroid2025.network.UserResponse;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserRepository {
    public interface LoginCallback {
        void onSuccess(UserResponse user);
        void onError(Throwable t);
    }

    public interface UsersCallback {
        void onSuccess(List<UserResponse> users);
        void onError(Throwable t);
    }

    public interface UserCallback {
        void onSuccess(UserResponse user);
        void onError(Throwable t);
    }

    private final APIService api = RetrofitClient.apiService();

    public void login(String username, String password, LoginCallback cb) {
        LoginRequest req = new LoginRequest(username, password);
        api.login(req).enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(Call<UserResponse> call,
                                   Response<UserResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    cb.onSuccess(response.body());
                } else {
                    cb.onError(new Exception("Login failed: " + response.code()));
                }
            }

            @Override
            public void onFailure(Call<UserResponse> call, Throwable t) {
                cb.onError(t);
            }
        });
    }

    public void fetchUsers(UsersCallback cb) {
        api.getUsers().enqueue(new Callback<List<UserResponse>>() {
            @Override
            public void onResponse(Call<List<UserResponse>> call,
                                   Response<List<UserResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    cb.onSuccess(response.body());
                } else {
                    cb.onError(new Exception("Fetch users failed: HTTP " + response.code()));
                }
            }
            @Override
            public void onFailure(Call<List<UserResponse>> call, Throwable t) {
                cb.onError(t);
            }
        });
    }

    public void createUser(
            String username,
            int age,
            String tip_user,
            String password,
            UserCallback cb
    ) {
        UserRequest req = new UserRequest(username, age, tip_user, password);
        api.createUser(req).enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(Call<UserResponse> call,
                                   Response<UserResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    cb.onSuccess(response.body());
                } else {
                    cb.onError(new Exception("Create user failed: HTTP " + response.code()));
                }
            }
            @Override
            public void onFailure(Call<UserResponse> call, Throwable t) {
                cb.onError(t);
            }
        });
    }

    public void updateUser(
            int id,
            String username,
            int age,
            String tip_user,
            String password,
            UserCallback cb
    ) {
        UserRequest req = new UserRequest(username, age, tip_user, password);
        api.updateUser(id, req).enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(Call<UserResponse> call,
                                   Response<UserResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    cb.onSuccess(response.body());
                } else {
                    cb.onError(new Exception("Update user failed: HTTP " + response.code()));
                }
            }
            @Override
            public void onFailure(Call<UserResponse> call, Throwable t) {
                cb.onError(t);
            }
        });
    }
}
