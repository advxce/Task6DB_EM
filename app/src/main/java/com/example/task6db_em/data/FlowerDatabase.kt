package com.example.task6db_em.data

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.task6db_em.data.dao.FlowerDao
import com.example.task6db_em.data.entities.Bouquet
import com.example.task6db_em.data.entities.Flowers
import com.example.task6db_em.data.entities.FlowersInBouquetCrossRef

@Database(
    entities = [
        Bouquet::class,
        Flowers::class,
        FlowersInBouquetCrossRef::class
    ],
    version = 5,
    exportSchema = true,
    autoMigrations = [
        AutoMigration(from = 1, to = 2),
        AutoMigration(from = 2, to = 3)
    ]
)
abstract class FlowerDatabase : RoomDatabase() {
    abstract fun flowerDao(): FlowerDao
}