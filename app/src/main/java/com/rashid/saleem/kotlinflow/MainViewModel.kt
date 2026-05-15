package com.rashid.saleem.kotlinflow

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.kotlinflow.data.ChatRepository
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {

    private val TAG = "MainViewModel"

    val repository = ChatRepository()

    init {

        repository
            .messagesLiveData
            .observeForever { msg ->
                Log.d(TAG, "liveData: $msg")
            }

        viewModelScope.launch {
            repository
                .messagesFlow
                .collect { msg ->
                    Log.d(TAG, "flow: $msg")
                }
        }

    }


    fun fetchMessages() = viewModelScope.launch {
        // repository.triggerLiveDataTestMessages()

        repository.triggerFlowTestMessages()

    }

}