package com.example.task6db_em.data.entities

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation


data class FlowersInBouquetRelation(
    @Embedded
    val bouquet: Bouquet,
    @Relation(
        parentColumn = Bouquet.BOUQUET_ID,
        entityColumn = Flowers.FLOWERS_ID,
        associateBy = Junction(
            value = FlowersInBouquetCrossRef::class,
            parentColumn = FlowersInBouquetCrossRef.BOUQUET_ID_CROSS_REF,
            entityColumn = FlowersInBouquetCrossRef.FLOWERS_ID_CROSS_REF
        )
    )
    val flowers: List<Flowers>
)
