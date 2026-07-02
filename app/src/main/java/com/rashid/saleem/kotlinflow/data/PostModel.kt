package com.rashid.saleem.kotlinflow.data

data class PostModel(
    val id: Int,
    val title: String,
    val description: String,
)


val dummyPosts = listOf(
    PostModel(
        id = 1,
        title = "Introduction to Kotlin",
        description = "Learn the basics of Kotlin programming language."
    ),
    PostModel(
        id = 2,
        title = "Understanding Coroutines",
        description = "Explore asynchronous programming with Kotlin Coroutines."
    ),
    PostModel(
        id = 3,
        title = "Jetpack Compose Basics",
        description = "Build modern Android UIs using Jetpack Compose."
    ),
    PostModel(
        id = 4,
        title = "State Management in Compose",
        description = "Learn how to manage UI state effectively in Compose."
    ),
    PostModel(
        id = 5,
        title = "Navigation in Compose",
        description = "Navigate between screens using Navigation Compose."
    ),
    PostModel(
        id = 6,
        title = "Working with ViewModel",
        description = "Use ViewModel to survive configuration changes."
    ),
    PostModel(
        id = 7,
        title = "Kotlin Flow Overview",
        description = "Understand Cold Flow, StateFlow, and SharedFlow."
    ),
    PostModel(
        id = 8,
        title = "Dependency Injection with Hilt",
        description = "Simplify dependency management using Hilt."
    ),
    PostModel(
        id = 9,
        title = "Room Database Guide",
        description = "Store and retrieve local data using Room."
    ),
    PostModel(
        id = 10,
        title = "Android Testing Essentials",
        description = "Write unit tests and UI tests for Android applications."
    )
)