package com.example.task6db_em

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.room.Room
import com.example.task6db_em.data.FlowerDatabase
import com.example.task6db_em.data.migrations.MIGRATION_3_4
import com.example.task6db_em.data.migrations.MIGRATION_4_5
import com.google.android.gms.tasks.Task
import com.google.firebase.Firebase
import com.google.firebase.app
import com.google.firebase.iid.FirebaseInstanceIdReceiver
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal
import com.google.firebase.messaging.FirebaseMessaging

class App: Application() {

    lateinit var db: FlowerDatabase

    override fun onCreate() {
        super.onCreate()

        createNotificationChannel()

        FirebaseMessaging.getInstance().token.addOnCompleteListener{ task ->
            if(!task.isSuccessful){
                return@addOnCompleteListener
            }

            val token = task.result
            println("token app $token")
        }



        db = Room.databaseBuilder(
            this,
            FlowerDatabase::class.java,
            "flower_database"
        )
            .addMigrations(MIGRATION_3_4)
            .addMigrations(MIGRATION_4_5)
            .build()
    }
    private fun createNotificationChannel() {
        // Проверка не обязательна, так как твой minSdk = 26, но это хороший тон в Android
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelId = "fcm_default_channel" // ID канала (запомни его)
            val channelName = "Важные уведомления" // Имя, которое пользователь увидит в настройках
            val importance = NotificationManager.IMPORTANCE_HIGH // Высокий приоритет (всплывающее окно)

            val channel = NotificationChannel(channelId, channelName, importance).apply {
                description = "Канал для получения пуш-уведомлений от Firebase"
            }

            // Регистрируем канал в системе
            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}