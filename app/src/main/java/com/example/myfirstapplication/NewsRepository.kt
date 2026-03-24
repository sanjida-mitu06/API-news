package com.example.myfirstapplication

import android.content.Context
import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.myfirstapplication.data.AppDatabase
import com.example.myfirstapplication.data.Article
import com.example.myfirstapplication.data.ArticleDao
import com.example.myfirstapplication.data.KtorFitInstance
import kotlinx.coroutines.flow.Flow


class NewsRepository (val db: AppDatabase){

    @OptIn(ExperimentalPagingApi::class)
    fun getNews (): Flow<PagingData<Article>>{
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),

            remoteMediator = NewsRemoteMediator(db),
            pagingSourceFactory = {
                db.articleDao().pagingSource()
            }
        ).flow
    }
}


















/*
class NewsRepository(
    private val dao: ArticleDao){
    fun getLocalArticles(): Flow<List<Article>>{
        return dao.getAllArticles()
    }

    suspend fun getTopNews(
        country: String,
        category: String
    ){
        Log.e("TT", "response before ")

        val response = KtorFitInstance.api.getNews(page = 1)

        Log.e("TT", "response count ${response.articles.size}")
        dao.clearArticles()
        dao.insertArticles(response.articles)
    }
}
*/





/*class NewsRepository {
    suspend fun getTopNews(
        country: String,
        category: String
    ): List<Article> {
        val response = KtorFitInstance.api.getTopNews(country, category)
        return response.articles
    }

}*/
