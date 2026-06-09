package com.example.task6db_em.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.task6db_em.data.entities.Bouquet.Companion.BOUQUET_TABLE_NAME

@Entity(tableName = BOUQUET_TABLE_NAME)
data class Bouquet(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(BOUQUET_ID)
    val id:Long = 0,
    val bouquetName:String,
    @ColumnInfo(defaultValue = "1")
    val countBouquetInOrder: Int = 1,
//    @ColumnInfo(defaultValue = "0")
    val price: Int?,
    @ColumnInfo(defaultValue = "0")
    val craftPaper: Boolean = false
) {
    companion object{
        const val BOUQUET_ID = "id"
        const val BOUQUET_TABLE_NAME = "bouquet"
    }
}
