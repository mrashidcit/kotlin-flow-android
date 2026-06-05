package com.rashid.saleem.kotlinflow

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.kotlinflow.data.ChatRepository
import com.rashid.saleem.kotlinflow.data.CounterRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.launch
import java.util.concurrent.TimeoutException

class MainViewModel: ViewModel() {

    private val TAG = "MainViewModel"

    val repository = ChatRepository()
    val counterRepository = CounterRepository()

    init {

        /**
        viewModelScope.launch {
            counterRepository
                .getCounter()
                .retry(3) { ex ->
                    Log.d(TAG, "counter: Retry")
                    ex is TimeoutException
                }
                .catch { ex ->
                    Log.e(TAG, ex.message, ex)
                    emit(-1)
                }
                .collect { value ->
                    Log.d(TAG, "counter: $value")

                }
        }
        */

    }

    fun button1OnClick() = viewModelScope.launch {
        counterRepository
            .getCounter()
            .onCompletion {
                Log.d(TAG, "button1OnClick: onCompletion")
            }
            .collect { value ->
                Log.d(TAG, "button1OnClick: $value")
            }
    }

    fun button2OnClick() = viewModelScope.launch {
        counterRepository
            .getCounter()
            .onCompletion {
                Log.d(TAG, "button2OnClick: onCompletion")
            }
            .collect { value ->
                Log.d(TAG, "button2OnClick: $value")
            }
    }




    fun fetchMessages() = viewModelScope.launch {
        // repository.triggerLiveDataTestMessages()

        repository.triggerFlowTestMessages()

    }

}