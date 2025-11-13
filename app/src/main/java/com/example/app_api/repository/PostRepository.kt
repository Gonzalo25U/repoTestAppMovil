package com.example.app_api.repository

import com.example.app_api.data.model.Post
import com.example.app_api.data.remote.RetrofitInstance

class PostRepository{
    suspend fun getPosts(): List<Post>{
        return RetrofitInstance.api.getPosts()

    }
}