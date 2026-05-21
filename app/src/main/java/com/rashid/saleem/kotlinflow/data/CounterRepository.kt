package com.rashid.saleem.kotlinflow.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import java.util.concurrent.TimeoutException

class CounterRepository {

    fun getCounter(): Flow<Int> = flow {

        for (i in 1..5) {

            if (i == 3) {
                throw TimeoutException("Unable to load data.")
            } else {
                emit(i)
            }


        }

    }


    //fun getCounter(): Flow<Int> = flowOf(1, 2, 3)


//    fun getCounter(): Flow<Int> {
//
////        val values = listOf(1,2,3,4,5)
//        // val values = arrayOf(1,2,3,4,5)
//        val values = (1..5)
//
//        return values.asFlow()
//
//    }

}