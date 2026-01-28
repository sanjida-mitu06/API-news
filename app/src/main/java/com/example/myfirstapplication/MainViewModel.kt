package com.example.myfirstapplication

import android.view.View
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstapplication.data.KtorFitInstance
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    init {
        //fetchNews()
    }

    fun fetchNews() {
        viewModelScope.launch(IO) {
            try {
                val response = KtorFitInstance.api.getTopNews("us", "business")
                println("response $response")

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

}