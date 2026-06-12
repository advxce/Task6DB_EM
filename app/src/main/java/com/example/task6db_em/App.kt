package com.example.task6db_em

import android.app.Application
import androidx.room.Room
import com.apollographql.apollo.ApolloClient
import com.example.task6db_em.data.FlowerDatabase
import com.example.task6db_em.data.migrations.MIGRATION_3_4
import com.example.task6db_em.data.migrations.MIGRATION_4_5

class App : Application() {

    lateinit var db: FlowerDatabase
    lateinit var apolloClient: ApolloClient

    override fun onCreate() {
        super.onCreate()
        apolloClient = ApolloClient.Builder()
            .serverUrl("https://countries.trevorblades.com/")
            .build()
        db = Room.databaseBuilder(
            this,
            FlowerDatabase::class.java,
            "flower_database"
        )
            .addMigrations(MIGRATION_3_4)
            .addMigrations(MIGRATION_4_5)
            .build()
    }

}