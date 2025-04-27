package com.example.proiectandroid2025.network;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface APIService {
    @POST("users/login")
    Call<UserResponse> login(@Body LoginRequest credentials);

    @GET("users")
    Call<List<UserResponse>> getUsers();
    @POST("users")
    Call<UserResponse> createUser(@Body UserRequest user);

    @PUT("users/{id}")
    Call<UserResponse> updateUser(
            @Path("id") int id,
            @Body UserRequest user
    );

}
