package com.example.app_api.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_api.data.model.Post
import com.example.app_api.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel() : ViewModel() {
    private val repository = PostRepository()
    private val _postList = MutableStateFlow<List<Post>>(emptyList())
    val postList: StateFlow<List<Post>> = _postList

    init {
        fetchPost()
    }

    private fun fetchPost() {
        viewModelScope.launch {
            try {
                Log.d("PostViewModel", "Iniciando petición...")
                val posts = repository.getPosts()
                Log.d("PostViewModel", "Posts obtenidos: ${posts.size}")
                _postList.value = posts
            } catch (e: Exception) {
                Log.e("PostViewModel", "Error al obtener Datos: ${e.message}")
                e.printStackTrace()
            }
        }
    }
}