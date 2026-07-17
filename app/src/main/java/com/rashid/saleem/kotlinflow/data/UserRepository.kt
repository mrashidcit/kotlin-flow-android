package com.rashid.saleem.kotlinflow.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.random.Random

class UserRepository {

    fun getUser(): User {

        return User(
            id = "${Random.nextInt()}",
            name = "Rashid Saleem",
            address = "Lahore, Pakistan"
        )
    }

    fun getUsersList(): Flow<List<User>> = flow {
        emit(dummyUsers)
    }

    fun getUsers(): Flow<User> = flow {
        dummyUsers.onEach { user ->
            emit(user)
        }
    }

    fun searchUsers(query: String): Flow<List<User>> = flow {
        val filteredUsers = dummyUsers.filter { user ->
            user.name.contains(query) || user.address.contains(query)
        }
        emit(filteredUsers)
    }


}

data class User(
    val id: String,
    val name: String,
    val address: String,
    val isActive: Boolean = true
) {
    companion object {
        fun empty() = User(
            id = "",
            name = "",
            address = ""
        )
    }
}

val dummyUsers = listOf(
    User(
        id = "1",
        name = "Rashid Saleem",
        address = "Lahore, Pakistan",
        isActive = true,
    ),
    User(
        id = "2",
        name = "Ali Khan",
        address = "Karachi, Pakistan",
        isActive = true,
    ),
    User(
        id = "3",
        name = "Ayesha Ahmed",
        address = "Islamabad, Pakistan",
        isActive = true,
    ),
    User(
        id = "4",
        name = "Usman Malik",
        address = "Multan, Pakistan",
        isActive = false,
    ),
    User(
        id = "5",
        name = "Fatima Noor",
        address = "Faisalabad, Pakistan",
        isActive = false,
    )
)