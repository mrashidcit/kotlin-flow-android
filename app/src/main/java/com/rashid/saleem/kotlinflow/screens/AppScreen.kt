package com.rashid.saleem.kotlinflow.screens

import kotlinx.serialization.Serializable

@Serializable
sealed class AppScreen {

    @Serializable
    data object PostList: AppScreen()

    @Serializable
    data class PostDetail(val postId: Int): AppScreen()
}