package com.rashid.saleem.kotlinflow.data

import kotlin.random.Random

class UserRepository {

    fun getUser(): User {

        return User(
            id = "${Random.nextInt()}",
            name = "Rashid Saleem",
            address = "Lahore, Pakistan"
        )
    }


}

data class User(
    val id: String,
    val name: String,
    val address: String,
) {
    companion object {
        fun empty() = User(
            id = "",
            name = "",
            address = ""
        )
    }
}