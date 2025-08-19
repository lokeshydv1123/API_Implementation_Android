package com.example.api;

import com.example.api.DummyUsers.DummyUsers;
import com.example.api.Products.ProductResponse;
import com.example.api.Products.UserRequest;
import com.example.api.Products.UserResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {
    @POST("users/add")
    Call<UserResponse> createUser(@Body UserRequest request);

    @GET("products")
    Call<ProductResponse> getProducts();

    @GET("users")
    Call<DummyUsers> getDummyUsers();

}

