package com.rashid.saleem.kotlinflow.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow

class ChatRepository {

    private val _messagesLiveData = MutableLiveData<String>()
    val messagesLiveData: LiveData<String> = _messagesLiveData

    private val _messagesFlow = MutableSharedFlow<String>()
    val messagesFlow: SharedFlow<String> = _messagesFlow


    suspend fun triggerLiveDataTestMessages() {
        _messagesLiveData.postValue("Hello")
        delay(100)
        _messagesLiveData.postValue("How are you ?")
        delay(100)
        _messagesLiveData.postValue("Message 1")
        delay(100)
        _messagesLiveData.postValue("Message 2")
        delay(100)
        _messagesLiveData.postValue("Message 3")
        delay(100)
        _messagesLiveData.postValue("Message 4")
        delay(100)
        _messagesLiveData.postValue("Message 5")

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

    suspend fun sendMessage(msg: String) {
        _messagesFlow.emit(msg)
    }



















}