package com.example.myfirstapplication.data

import android.util.Log
import androidx.compose.ui.input.key.Key
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.json
import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging

const val API_KEY = "58e8cd76398f497fb7bb7044f3210fb4"
//top-headlines?country=us&category=business&apiKey=58e8cd76398f497fb7bb7044f3210fb4

interface NewsApi{
    @GET("top-headlines")
    suspend fun getTopNews(
        @Query ("country") countryName: String,
        @Query ("category") category: String,
        @Query ("apiKey")apiKey: String = API_KEY
    ): ArticleResponse

    @GET("everything?q=tesla&from=2026-01-08&sortBy=publishedAt&pageSize=20")
    suspend fun getNews(
        @Query ("apiKey")apiKey: String = API_KEY,
        @Query ("page")page: Int,
    ): ArticleResponse
}

val ktorClient = HttpClient(Android){
    install(ContentNegotiation){
        json()
    }
    install(Logging) {
        logger = Logger.DEFAULT
        level = LogLevel.BODY
        logger = object : Logger{
            override fun log(message: String) {
                Log.e("API", message)
            }
        }
    }
}

object KtorFitInstance{
    private const val BASE_URL = "https://newsapi.org/v2/"

    private val ktorfit = Ktorfit.Builder()
        .baseUrl(BASE_URL)
        .httpClient(ktorClient)
        .build()

    val api: NewsApi = ktorfit.createNewsApi()
}