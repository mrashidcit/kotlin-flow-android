package com.rashid.saleem.kotlinflow

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.kotlinflow.data.ChatRepository
import com.rashid.saleem.kotlinflow.data.CounterRepository
import com.rashid.saleem.kotlinflow.data.User
import com.rashid.saleem.kotlinflow.data.UserRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.toList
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

//    val userAddresses = userRepository
//        .getUsersList()
//        .map { users ->
//            users.map { user ->
//                user.address
//            }
//        }
//        .onEach { userAddresses ->
//            Log.d(TAG, "userAddresses: ${userAddresses.size}")
//            userAddresses.forEach { address ->
//                Log.d(TAG, "    $address")
//            }
//        }
//        .stateIn(
//            scope = viewModelScope,
//            started = SharingStarted.Eagerly,
//            initialValue = emptyList()
//        )

//    val filteredUsers = userRepository
//        .getUsersList()
//        .map {
//            it.filter { user -> user.isActive }
//        }
//        .stateIn(
//            scope = viewModelScope,
//            started = SharingStarted.Eagerly,
//            initialValue = emptyList()
//        )
//
//    val filteredUsers2 = userRepository
//        .getUsers()
//        .filter { user -> !user.isActive }
//        .onEach { user ->
//            Log.d(TAG, "$user")
//        }
//        .stateIn(
//            scope = viewModelScope,
//            started = SharingStarted.Eagerly,
//            initialValue = User.empty()
//        )

    val _searchQuery: MutableStateFlow<String> = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    @OptIn(FlowPreview::class)
    val filteredUsers = searchQuery
        .debounce(5000L)
        .map { query ->
            Log.d(TAG, "filteredUsers: Api Call ... searchQuery = $query")
            userRepository
                .searchUsers(query)
                .toList()
                .getOrElse(0) { emptyList() }
        }
        .onEach { users ->
            Log.d(TAG, "filteredUsers: ${users.size} ")
            users.forEach { user ->
                Log.d(TAG, "    $user")
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = emptyList()
        )
















    fun test() { }

}

sealed interface UiEvent {
    data class ShowToast(val message: String): UiEvent
    data class NavigateNext(val route: String): UiEvent
    data object NavigateBack: UiEvent
}









