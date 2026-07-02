package com.rashid.saleem.kotlinflow.data

import android.util.Log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onCompletion

class PostRepository {

    private constructor()

    private val TAG = "PostRepository"

    fun getPosts(): Flow<List<PostModel>> = flow {
        Log.d(TAG, "getPosts: Producer Started")

        emit(dummyPosts)

//        while(true) {
//            delay(5000L)
//            // Getting data after every 5 seconds from Socket
//            // When data received then do some processing on it
//            // and Emit data in flow
//        }

    }.onCompletion {
        Log.d(TAG, "getPosts: Producer Stopped")
    }

    companion object {
        private var _instance: PostRepository? = null

        fun getInstance(): PostRepository {
            if (_instance != null) return _instance!!

            _instance = PostRepository()
            return _instance!!
        }
    }

}