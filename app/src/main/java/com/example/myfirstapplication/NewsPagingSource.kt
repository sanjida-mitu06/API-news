package com.example.myfirstapplication

import android.icu.text.Transliterator
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.myfirstapplication.data.Article
import com.example.myfirstapplication.data.KtorFitInstance

class NewsPagingSource: PagingSource<Int, Article>(){
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val page = params.key ?: 1
        return try {
            val response = KtorFitInstance.api.getNews(
                page = page
            )
            val articles = response.articles

            LoadResult.Page(
                data = articles,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (articles.isEmpty()) null else page + 1
            )
        } catch (e: Exception){
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.prevKey?.plus(1)?:
            state.closestPageToPosition(position)?.nextKey?.minus(1)
        }
    }
}