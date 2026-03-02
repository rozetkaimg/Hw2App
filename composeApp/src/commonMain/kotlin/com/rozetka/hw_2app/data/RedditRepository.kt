package com.rozetka.hw_2app.data

import kotlinx.coroutines.delay

data class RedditPost(
    val id: String,
    val subreddit: String,
    val author: String,
    val title: String,
    val content: String?,
    val upvotes: Int,
    val commentsCount: Int,
    val imageUrl: String? = null
)

class RedditRepository {
    fun getFeed(): List<RedditPost> {
        return listOf(
            RedditPost(
                id = "post_1",
                subreddit = "r/androiddev",
                author = "u/compose_master",
                title = "Jetpack Compose is the future of Android UI",
                content = "I've been using Compose for 6 months now and I can't imagine going back to XML...",
                upvotes = 1240,
                commentsCount = 89,
                imageUrl = "https://loremflickr.com/600/300/android"
            ),
            RedditPost(
                id = "post_2",
                subreddit = "r/Pikabu",
                author = "u/random_dude",
                title = "Пятничное моё! Сделал приложение для универа",
                content = null,
                upvotes = 4500,
                commentsCount = 320,

                imageUrl = "https://loremflickr.com/600/400/nature"
            ),
            RedditPost(
                id = "post_3",
                subreddit = "r/programming",
                author = "u/hacker_man",
                title = "How to exit Vim? A comprehensive guide.",
                content = "Step 1: Unplug your computer...",
                upvotes = 8900,
                commentsCount = 1205,
                imageUrl = null
            )
        )
    }
}

class LoginRepository {
    suspend fun login(login: String, pass: String): Result<Unit> {
        delay(1000)

        return if (login.isNotBlank() && pass.length >= 4) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("Неверный логин или пароль"))
        }
    }
}