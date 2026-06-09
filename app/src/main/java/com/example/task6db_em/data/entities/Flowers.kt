package com.example.task6db_em.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.task6db_em.data.entities.Flowers.Companion.FLOWERS_TABLE_NAME

@Entity(tableName = FLOWERS_TABLE_NAME)
data class Flowers(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(FLOWERS_ID)
    val id: Long = 0,
    val flowerName: String,
    val flowerCount: Int,
){
    companion object{
        const val FLOWERS_ID = "id"
        const val FLOWERS_TABLE_NAME = "flowers"
    }
}
