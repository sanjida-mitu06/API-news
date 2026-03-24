package com.example.myfirstapplication

import android.util.Log
import androidx.annotation.OptIn
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.myfirstapplication.data.AppDatabase
import com.example.myfirstapplication.data.Article
import com.example.myfirstapplication.data.KtorFitInstance
import kotlinx.io.IOException
import androidx.paging.*


@kotlin.OptIn(ExperimentalPagingApi::class)
class NewsRemoteMediator(
    private val db: AppDatabase
) : RemoteMediator<Int, Article>() {
    @kotlin.OptIn(ExperimentalPagingApi::class)
    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, Article>
    ): MediatorResult {
        return try {
            val page = when (loadType) {
                LoadType.REFRESH -> 1
                LoadType.PREPEND -> {
                    return MediatorResult.Success(true)
                }

                LoadType.APPEND -> {
                    state.pages.size + 1
                }
            }
            Log.e("TT", "page num $page ")
            val response = KtorFitInstance.api.getNews(page = page)
            val articles = response.articles
            db.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    db.articleDao().clearArticles()
                }

                db.articleDao().insertArticles(articles)
            }
            Log.e("TT", "page num $page end ${articles.isEmpty()}")
            MediatorResult.Success(
                endOfPaginationReached = articles.isEmpty()
            )
        } catch (e: IOException){
            MediatorResult.Error(e)
        } catch (e: Exception ){
            MediatorResult.Error(e)
        }
    }
}
