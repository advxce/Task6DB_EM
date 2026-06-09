package com.example.task6db_em

import android.app.Application
import androidx.room.Room
import com.example.task6db_em.data.FlowerDatabase

class App: Application() {

    lateinit var db: FlowerDatabase

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(
            this,
            FlowerDatabase::class.java,
            "flower_database"
        )
            .build()
    }

}