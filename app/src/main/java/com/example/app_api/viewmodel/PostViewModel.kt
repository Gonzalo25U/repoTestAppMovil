package com.example.app_api.viewmodel

import com.example.app_api.data.model.Post
import com.example.app_api.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PostViewModel(){
    private val repository = PostRepository()
    private val _postList = MutableStateFlow<List<Post>>(emptyList())
    val postList: StateFlow<List<Post>> =_postList
    init {
        fetchPost()
    }
    private fun fetchPost(){
        viewModelScope.launch{
            try {
                _postList.value = repository.getPosts()
            }
            catch (e: Exception){
                println("Error al obtener Datos: ${e.localizedMessage}")
            }
        }
    }
}