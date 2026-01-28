package com.example.myfirstapplication.data

import androidx.compose.ui.input.key.Key
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.json
import de.jensklingenberg.ktorfit.Ktorfit

const val API_KEY = "58e8cd76398f497fb7bb7044f3210fb4"
//top-headlines?country=us&category=business&apiKey=58e8cd76398f497fb7bb7044f3210fb4

interface NewsApi{
    @GET("top-headlines")
    suspend fun getTopNews(
        @Query ("country") countryName: String,
        @Query ("category") category: String,
        @Query ("apiKey")apiKey: String = API_KEY
    ): ArticleResponse
}

val ktorClient = HttpClient(Android){
    install(ContentNegotiation){
        json()
    }
}

object KtorFitInstance{
    private const val BASE_URL = "https://newsapi.org/v2/"

    private val ktorfit = Ktorfit.Builder()
        .baseUrl(BASE_URL)
        .httpClient(ktorClient)
        .build()

    val api: NewsApi = ktorfit.create()
}