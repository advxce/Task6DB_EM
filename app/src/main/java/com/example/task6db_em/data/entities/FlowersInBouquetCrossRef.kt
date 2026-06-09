package com.example.task6db_em.data.entities

import androidx.room.Entity
import com.example.task6db_em.data.entities.FlowersInBouquetCrossRef.Companion.BOUQUET_FLOWERS_CROSS_REF_TABLE_NAME
import com.example.task6db_em.data.entities.FlowersInBouquetCrossRef.Companion.BOUQUET_ID_CROSS_REF
import com.example.task6db_em.data.entities.FlowersInBouquetCrossRef.Companion.FLOWERS_ID_CROSS_REF

@Entity(
    tableName = BOUQUET_FLOWERS_CROSS_REF_TABLE_NAME,
    primaryKeys = [BOUQUET_ID_CROSS_REF, FLOWERS_ID_CROSS_REF]
)
data class FlowersInBouquetCrossRef(
    val bouquetId: Long,
    val flowerId: Long,
    val flowerCountInBouquet: Int

){
    companion object{
        const val BOUQUET_ID_CROSS_REF = "bouquetId"
        const val FLOWERS_ID_CROSS_REF = "flowerId"
        const val BOUQUET_FLOWERS_CROSS_REF_TABLE_NAME = "bouquet_flowers_cross_ref"
    }
}
