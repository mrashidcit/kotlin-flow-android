package com.rashid.saleem.kotlinflow

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.kotlinflow.data.ChatRepository
import com.rashid.saleem.kotlinflow.data.CounterRepository
import com.rashid.saleem.kotlinflow.data.User
import com.rashid.saleem.kotlinflow.data.UserRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.concurrent.TimeoutException

class MainViewModel: ViewModel() {

    private val TAG = "MainViewModel"

    val repository = ChatRepository()
    val counterRepository = CounterRepository()
    val userRepository = UserRepository()

    private val _stateFlow: MutableStateFlow<User> = MutableStateFlow(User.empty())
    val stateFlow: StateFlow<User> = _stateFlow.asStateFlow()

    private val _events: MutableSharedFlow<UiEvent> = MutableSharedFlow(2)
    val events: SharedFlow<UiEvent> = _events.asSharedFlow()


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

    fun fetchUser() {
        val user = userRepository.getUser()

        _stateFlow.update { user }

    }


    fun showToast() = viewModelScope.launch {
        val event = UiEvent.ShowToast("Successfully Updated!")
        _events.emit(event)
    }

    fun navigateNext() = viewModelScope.launch {
        val event = UiEvent.NavigateNext("Setting")
        _events.emit(event)
    }

    fun navigateBack() = viewModelScope.launch {
        val event = UiEvent.NavigateBack
        _events.emit(event)
    }





    fun fetchMessages() = viewModelScope.launch {
        // repository.triggerLiveDataTestMessages()

        repository.triggerFlowTestMessages()

    }

}

sealed interface UiEvent {
    data class ShowToast(val message: String): UiEvent
    data class NavigateNext(val route: String): UiEvent
    data object NavigateBack: UiEvent
}









