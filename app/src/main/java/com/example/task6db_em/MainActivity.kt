package com.example.task6db_em

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.task6db_em.data.FlowerDatabase
import com.example.task6db_em.data.dao.FlowerDao
import com.example.task6db_em.data.entities.Bouquet
import com.example.task6db_em.data.entities.Flowers
import com.example.task6db_em.data.entities.FlowersInBouquetRelation
import com.example.task6db_em.ui.authorized.AuthorizedScreen
import com.example.task6db_em.ui.chat.ChatScreen
import com.example.task6db_em.ui.chat.MyChatsScreen
import com.example.task6db_em.ui.navigation.NavViewModel
import com.example.task6db_em.ui.navigation.Screen
import com.example.task6db_em.ui.theme.Task6DB_EMTheme
import com.example.task6db_em.ui.users.UsersScreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.getValue

class MainActivity : ComponentActivity(){

    var appDb: FlowerDatabase? = null

    val navViewModel by viewModels<NavViewModel>()

//    var currentScreen by mutableStateOf<Screen>(Screen.AuthorizedScreen)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appDb = (this.application as App).db
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val currentScreen by navViewModel.currentScreen.collectAsState()
            val permissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestPermission()
            ) { isGranted ->
                if (isGranted) {
                    Toast.makeText(context, "Разрешение на пуши получено!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Вы отклонили пуши. Уведомления не придут.", Toast.LENGTH_LONG).show()
                }
            }


            LaunchedEffect(Unit) {

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    val hasPermission = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED

                    if (!hasPermission) {
                        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                }
            }




            Task6DB_EMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        modifier = Modifier.padding(innerPadding),
//                        appDb!!
//                    )

                    when (currentScreen) {
                        Screen.AuthorizedScreen -> AuthorizedScreen(Modifier.padding(innerPadding), navViewModel)
                        is Screen.UsersScreen -> {
                            val usersScreenVal = currentScreen as Screen.UsersScreen
                            UsersScreen(usersScreenVal.username, navViewModel = navViewModel)
                        }
                        is Screen.ChatScreen -> {
                            val chatScreenVal = currentScreen as Screen.ChatScreen
                            ChatScreen(
                                yourName = chatScreenVal.username,
                                chatId = chatScreenVal.chatId,
                                partnerName = chatScreenVal.partnerName,
                                navViewModel = navViewModel)
                        }
                        is Screen.MyChatsScreen -> {
                            val screenVal = currentScreen as Screen.MyChatsScreen
                            MyChatsScreen(
                                yourName = screenVal.username,
                                navViewModel = navViewModel
                            )
                        }
                    }


                }
            }
        }
    }

//    override fun navigateTo(screen: Screen) {
//        currentScreen = screen
//    }
}

@Composable
fun Greeting(modifier: Modifier, appDatabase: FlowerDatabase) {
    val context = LocalContext.current
//  context.deleteDatabase("flower_database")


    val flowerDao = appDatabase.flowerDao()
    var bouquets by remember { mutableStateOf<List<Bouquet>>(emptyList()) }
    val scope = rememberCoroutineScope()

    var updateBouquetTrigger by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        flowerDao.smartInsertFlower(
            Flowers(
                flowerName = "Tulpan",
                flowerCount = 30
            )
        )
        flowerDao.smartInsertFlower(
            Flowers(
                flowerName = "Red Rose",
                flowerCount = 30
            )
        )
//        flowerDao.deleteAllFlowers()
    }

    LaunchedEffect(updateBouquetTrigger) {
        bouquets = flowerDao.getAllBouquets()
        println(flowerDao.getAllBouquets())
        println(flowerDao.getAllFlowers())

    }


    println("bouquets.size: ${bouquets.size}")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp)
    ) {
        LazyColumn() {
            items(items = bouquets) {
                BouquetItem(bouquet = it)
            }
        }
        Row() {
            BouquetPresentation(
                bouquetName = "Beautiful bouquet",
                flowerList = listOf(
                    Flowers(
                        flowerName = "Red Rose",
                        flowerCount = 3
                    ),
                    Flowers(
                        flowerName = "White Rose",
                        flowerCount = 10
                    )
                ),
                scope = scope,
                flowerDao = flowerDao,
                updateBouquetTrigger = {
                    updateBouquetTrigger++
                }
            )
            BouquetPresentation(
                bouquetName = "Red bouquet",
                flowerList = listOf(
                    Flowers(
                        flowerName = "Red Rose",
                        flowerCount = 3
                    ),
                    Flowers(
                        flowerName = "Tulpan",
                        flowerCount = 10
                    )
                ),
                scope = scope,
                flowerDao = flowerDao,
                updateBouquetTrigger = {
                    updateBouquetTrigger++
                }
            )
        }
    }
}


@Composable
fun BouquetPresentation(
    bouquetName: String,
    flowerList: List<Flowers>,
    scope: CoroutineScope,
    flowerDao: FlowerDao,
    updateBouquetTrigger: ()->Unit
) {
    Column() {
        Button(onClick = {
            scope.launch(Dispatchers.IO) {
                flowerDao.insertFlowersInBouquet(
                    FlowersInBouquetRelation(
                        bouquet = Bouquet(bouquetName = bouquetName, price = 30),
                        flowers = flowerList
                    )
                )
                updateBouquetTrigger()
            }
        }) {
            Text(text = "добавить букет")
        }
        Button(onClick = {
            scope.launch(Dispatchers.IO) {
                flowerDao.boughtBouquet(3)
                updateBouquetTrigger()
            }
        }) {
            Text(text = "купить букет")
        }
    }

}

@Composable
fun BouquetItem(
    bouquet: Bouquet
) {
    Column() {
        Text(text = bouquet.bouquetName)
        Text(text = "осталось на складе: ${bouquet.countBouquetInOrder}")
        Text(text = "осталось на складе: ${bouquet.price ?: null}")
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Task6DB_EMTheme {
    }
}