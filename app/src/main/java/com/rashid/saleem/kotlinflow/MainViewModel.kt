package com.rashid.saleem.kotlinflow

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.kotlinflow.data.ChatRepository
import com.rashid.saleem.kotlinflow.data.CounterRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.launch
import java.util.concurrent.TimeoutException

class MainViewModel: ViewModel() {

    private val TAG = "MainViewModel"

    val repository = ChatRepository()
    val counterRepository = CounterRepository()

    init {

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

    }


    fun fetchMessages() = viewModelScope.launch {
        // repository.triggerLiveDataTestMessages()

        repository.triggerFlowTestMessages()

    }

}