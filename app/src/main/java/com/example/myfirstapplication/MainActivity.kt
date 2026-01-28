package com.example.myfirstapplication

import android.net.Uri
import java.text.SimpleDateFormat
import java.util.TimeZone
import android.os.Bundle
import android.text.format.DateUtils
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.AccessTime
//import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import java.util.Locale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.example.myfirstapplication.data.Article
import com.example.myfirstapplication.data.ArticleResponse
import com.example.myfirstapplication.data.jsonResponse
import com.example.myfirstapplication.ui.theme.MyFirstApplicationTheme
import kotlinx.serialization.json.Json
import androidx.navigation.compose.*
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.toRoute
/*import com.example.myfirstapplication.data.DetailRoute
import com.example.myfirstapplication.data.DetailScreenInfoType*/
import kotlinx.serialization.encodeToString
import okio.Utf8
import java.lang.reflect.Type
import java.net.URLEncoder
import java.net.URLDecoder
import kotlin.reflect.typeOf


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val articleResponse = Json.decodeFromString<ArticleResponse>(jsonResponse)
        //Log.e("Main", "article $articleResponse")





        enableEdgeToEdge()
        setContent {
            //val viewModel = viewModel<MainViewModel>()
            val viewModel = ViewModelProvider(this)[MainViewModel::class.java]
            viewModel.fetchNews()
            MyFirstApplicationTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "List"
                ){
                    composable("List") {
                        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                            LazyColumn(modifier = Modifier.padding(innerPadding)) {
                                /*items(articleResponse.articles) { article ->
                                    ArticleItem(article)
                                }*/
                                items(articleResponse.articles) { article ->
                                    ArticleImage(
                                        article = article,
                                        onClick = {
                                            val articleJson = Uri.encode(
                                                Json.encodeToString(article)
                                            )


                                            navController.navigate("detail/$articleJson")
                                            //Log.e("TT", "articleJson >> $articleJson")
                                            //navController.navigate(DetailRoute(article))
                                        }
                                    )
                                }
                            }
                        }
                    }
                    composable(route = "detail/{article}",
                        arguments = listOf(
                            navArgument("article"){
                                type = NavType.StringType
                            }
                        )
                        ){ backStackEntry ->
                        val articleJson = backStackEntry.arguments?.getString("article")

                        val article = Json.decodeFromString<Article>(articleJson!!)

                        ArticleDetailScreen(article)
                    }
                        /*composable<DetailRoute> (
                            typeMap = mapOf(typeOf<Article>() to DetailScreenInfoType)
                        ){ backStackEntry ->

                            val detail =
                                backStackEntry.toRoute<DetailRoute>()

                            Log.e("TT","articleJson ${detail.info}")

                            *//*val article =
                                Json.decodeFromString<Article>(
                                    URLEncoder.encode(articleJson, "UTF-8")
                                )*//*

                            ArticleDetailScreen(detail.info)
                        }*/
                    }
                }
            }
        }
    }




/*@Composable
fun ArticleItem(article: Article) {

    Column(
        modifier = Modifier
            .padding(16.dp)
    ) {

        Text(
            text = "Author: ${article.author ?: ""}",
            style = MaterialTheme.typography.bodySmall
        )

        Text(
            text = article.title ?: "",
            style = MaterialTheme.typography.titleMedium)

        Text(
            text = article.description ?: "",
            style = MaterialTheme.typography.bodySmall
        )
    }
}*/

@Composable
fun ArticleImage(article: Article, onClick: () -> Unit){
    Row(
        modifier =  Modifier
            .padding(horizontal = 16.dp)
            .padding(vertical = 8.dp)
            .fillMaxWidth()
            .clickable{ onClick() },
        verticalAlignment = Alignment.Top
    ) {
       AsyncImage(
            model = article.urlToImage,
            contentDescription = "Article Image",
            modifier = Modifier
                .size(80.dp)
                .padding(end = 8.dp)
                .clip(RoundedCornerShape(6.dp)),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = article.title?:"",
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Filled.AccessTime,
                    contentDescription = "Published Time",
                    tint = Color.Gray,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(Modifier.width(5.dp))

                Text(
                    text = article.publishedAt ?.let { formatIsoToDayMonth(it) }?: "",
                    fontSize = 12.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.width(50.dp))
                Text(
                    text = "\uD83D\uDC41  970 views",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }


}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {


    MyFirstApplicationTheme {
        Greeting("Android")
    }
}

/*
fun formatIsoToDayMonth(isoDate: String): String {
    return try {
        val inputFormat = SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ss'Z'",
            Locale.getDefault()
        )

        inputFormat.timeZone = TimeZone.getTimeZone("UTC")

        val date = inputFormat.parse(isoDate) ?: return ""

        val outputFormat = SimpleDateFormat(
            "dd/MMM: hh mm a",
            Locale.getDefault()
        )

        outputFormat.format(date)
    } catch (e: Exception) {
        ""
    }
}
*/
@Composable
fun ArticleDetailScreen( article: Article){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(vertical = 18.dp)
    ) {
        AsyncImage(
            model = article.urlToImage,
            contentDescription = "Article Image",
            modifier = Modifier
                .fillMaxWidth()
                .height( 200.dp)
                .clip(RoundedCornerShape(10.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(16.dp))

        Text(
            text =  article.author ?: "",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = article.description ?: "",
            fontWeight = FontWeight.Light,
            fontSize = 16.sp
        )
    }
}

fun formatIsoToDayMonth(isoDate: String): String {
    return try {

        val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
        sdf.timeZone = TimeZone.getTimeZone("UTC")

        val time = sdf.parse(isoDate)?.time ?: return ""

        DateUtils.getRelativeTimeSpanString(
            time,
            System.currentTimeMillis(),
            DateUtils.MINUTE_IN_MILLIS
        ).toString()
    } catch (e: Exception) {
        ""
    }
}

