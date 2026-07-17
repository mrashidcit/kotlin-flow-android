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



















    fun test() { }

}

sealed interface UiEvent {
    data class ShowToast(val message: String): UiEvent
    data class NavigateNext(val route: String): UiEvent
    data object NavigateBack: UiEvent
}









