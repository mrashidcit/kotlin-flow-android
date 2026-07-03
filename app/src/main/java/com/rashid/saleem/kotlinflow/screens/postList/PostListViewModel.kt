package com.rashid.saleem.kotlinflow.screens.postList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rashid.saleem.kotlinflow.data.PostModel
import com.rashid.saleem.kotlinflow.data.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PostListViewModel: ViewModel() {

    private val TAG = "PostListViewModel"

    val repository: PostRepository = PostRepository.getInstance()

    // private val _postState = MutableStateFlow<List<PostModel>>(emptyList())
    val postState: SharedFlow<List<PostModel>> = repository
        .getPosts()
//        .stateIn(
//            scope = viewModelScope,
//            started = SharingStarted.Lazily,
//            initialValue = emptyList()
//        )
        .shareIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            replay = 1
        )

    init {

//        viewModelScope.launch {
//            repository
//                .getPosts()
//                .collect { posts ->
//                    _postState.value = posts
//                }
//        }
    }



}