package com.rashid.saleem.kotlinflow.screens.postList

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.kotlinflow.data.PostModel
import com.rashid.saleem.kotlinflow.data.PostRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PostListViewModel: ViewModel() {

    private val TAG = "PostListViewModel"

    val repository: PostRepository = PostRepository.getInstance()
    val postsState: StateFlow<List<PostModel>> = repository
        .getPosts()
        .onCompletion {
            Log.d(TAG, "$TAG - onCompletion")
        }
        .stateIn(
            scope = viewModelScope,
             // started = SharingStarted.Eagerly,
             // started = SharingStarted.Lazily,
             started = SharingStarted.WhileSubscribed(5000),
             // started = SharingStarted.WhileSubscribed(0),
            initialValue = emptyList()
        )

    var postCollectorJob: Job? = null

    fun startCollector() {
        Log.d(TAG, "$TAG - postCollectorJob -> Started")
        postCollectorJob = viewModelScope.launch(Dispatchers.IO) {
            postsState.collect {
                Log.d(TAG, "$TAG - posts: ${it.size}")
            }
        }
    }

    fun stopCollector() {
        Log.d(TAG, "$TAG - postCollectorJob -> Canceled")
        postCollectorJob?.cancel()
        postCollectorJob = null
    }



    /**
    private val _postsState: MutableStateFlow<List<PostModel>> = MutableStateFlow(emptyList())
    val postsState: StateFlow<List<PostModel>> = _postsState.asStateFlow()
    init {
        viewModelScope.launch(Dispatchers.IO) {
            repository
                .getPosts()
                .collect { posts ->
                    _postsState.value = posts
                    Log.d(TAG, "$TAG - posts: ${posts.size}")
                }

        }
    }
    */


}