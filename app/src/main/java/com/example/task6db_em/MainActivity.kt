package com.example.task6db_em

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.room.Room
import com.example.task6db_em.data.FlowerDatabase
import com.example.task6db_em.data.entities.Bouquet
import com.example.task6db_em.data.entities.Flowers
import com.example.task6db_em.data.entities.FlowersInBouquetRelation
import com.example.task6db_em.ui.theme.Task6DB_EMTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Task6DB_EMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier) {
    val context = LocalContext.current
//    context.deleteDatabase("flower_database")
    val appDatabase = Room.databaseBuilder(
        context.applicationContext,
        FlowerDatabase::class.java,
        "flower_database"
    )
        .build()

    val flowerDao = appDatabase.flowerDao()
    LaunchedEffect(Unit) {

        flowerDao.insertFlower(
            Flowers(
                flowerName = "Red Rose",
                flowerCount = 30
            )
        )

    }
//    LaunchedEffect(Unit) {
//        try {
//            flowerDao.insertFlowersInBouquet(
//                flowersInBouquet = FlowersInBouquetRelation(
//                    bouquet = Bouquet(bouquetName = "Beautiful bouquet"),
//                    flowers = listOf(
//                        Flowers(
//                            flowerName = "Red Rose",
//                            flowerCount = 3
//                        ),
//                        Flowers(
//                            flowerName = "White Rose",
//                            flowerCount = 10
//                        ),
//                    )
//
//                )
//            )
//        } catch (e: Exception){
//            println(e.message)
//        }
//
//    }

    LaunchedEffect(Unit) {
        delay(3000)
        println(flowerDao.getAllFlowers())
        println(flowerDao.getAllFlowersInBouquetsCrossRef())
        println(flowerDao.getBouquetWithFlowers(1))

    }

    Text(
        text = "Hello!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Task6DB_EMTheme {
    }
}