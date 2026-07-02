package com.rashid.saleem.kotlinflow.screens.postDetail

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.kotlinflow.data.PostRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PostDetailViewModel(
    val savedStateHandle: SavedStateHandle
): ViewModel() {

    private val TAG = "PostDetailViewModel"

    val repository: PostRepository = PostRepository.getInstance()

    init {

        val postId = savedStateHandle.get<Int>("postId")
        Log.d(TAG, "init: postId = $postId")

        viewModelScope.launch(Dispatchers.IO) {
            repository
                .getPosts()
                .collect { posts ->
                    Log.d(TAG, "$TAG - init: ${posts.size}")
                }
        }

    }

}