package com.rashid.saleem.kotlinflow

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.kotlinflow.data.ChatRepository
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {

    private val TAG = "MainViewModel"
    private val repository = ChatRepository()

    init {

        repository
            .messageLiveDate
            .observeForever { msg ->
                Log.d(TAG, "liveData: $msg")
            }

        viewModelScope.launch {
            repository
                .messageFlow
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