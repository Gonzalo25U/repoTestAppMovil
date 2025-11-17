package com.example.app_api.data.remote

import com.example.app_api.data.model.Post
import retrofit2.http.GET

interface ApiService{
    @GET("posts")
    suspend fun getPosts(): List<Post>
}