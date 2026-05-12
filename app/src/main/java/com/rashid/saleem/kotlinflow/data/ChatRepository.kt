package com.rashid.saleem.kotlinflow.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow

class ChatRepository {

    private val _messageLiveDate = MutableLiveData<String>()
    val messageLiveDate: LiveData<String> = _messageLiveDate

    private val _messageFlow = MutableSharedFlow<String>()
    val messageFlow: MutableSharedFlow<String> = _messageFlow



    suspend fun triggerLiveDataTestMessages() {
        _messageLiveDate.postValue("Hello")
        delay(200)
        _messageLiveDate.postValue("How are you ?")
        delay(200)
        _messageLiveDate.postValue("Message 1")
        delay(200)
        _messageLiveDate.postValue("Message 2")
        delay(200)
        _messageLiveDate.postValue("Message 3")
        delay(200)
        _messageLiveDate.postValue("Message 4")
        delay(200)
        _messageLiveDate.postValue("Message 5")
    }

    suspend fun sendMessage(msg: String) {
        _messageFlow.emit(msg)
    }

    suspend fun triggerFlowTestMessages() {
        sendMessage("Hello")
        sendMessage("How are you ?")
        sendMessage("Message 1")
        sendMessage("Message 2")
        sendMessage("Message 3")
        sendMessage("Message 4")
        sendMessage("Message 5")
    }

}