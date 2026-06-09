package com.example.task6db_em.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.task6db_em.data.entities.Bouquet
import com.example.task6db_em.data.entities.Flowers
import com.example.task6db_em.data.entities.FlowersInBouquetCrossRef
import com.example.task6db_em.data.entities.FlowersInBouquetRelation

@Dao
interface FlowerDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFlower(flower: Flowers): Long

    @Query("DELETE FROM flowers")
    suspend fun deleteAllFlowers()

    @Transaction
    suspend fun smartInsertFlower(flower: Flowers): Long {
        val currentFlower = flower
        val flowers = getAllFlowers()
        val result = flowers.find { it.flowerName == flower.flowerName }?.let { flower ->
            insertFlower(flower.copy(flowerCount = flower.flowerCount + currentFlower.flowerCount))
        } ?: run {
            insertFlower(currentFlower)
        }
        return result
    }

    @Transaction
    suspend fun smartInsertFlowerInBouquet(flower: Flowers): Long {
        return try {
            val currentFlower = flower
            val flowers = getAllFlowers()
            flowers.find { it.flowerName == flower.flowerName }?.let { flower ->
                if (flower.flowerCount >= currentFlower.flowerCount) {
                    insertFlower(flower.copy(flowerCount = flower.flowerCount))
                } else {
                    throw IllegalArgumentException("not enough flowers")
                }

            } ?: run {
                insertFlower(currentFlower)
            }
        } catch (e: Exception) {
            println(e.message)
            0
        }

    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBouquet(bouquet: Bouquet): Long

    @Transaction
    suspend fun smartInsertBouquet(bouquet: Bouquet): Long{
        val currentBouquet = bouquet
        val bouquets = getAllBouquets()
        val result = bouquets.find { it.bouquetName == bouquet.bouquetName }?.let { bouquet ->
            insertBouquet(bouquet.copy(countBouquetInOrder = bouquet.countBouquetInOrder + 1, price = currentBouquet.price))
        } ?: run {
            insertBouquet(currentBouquet)
        }
        return result
    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFlowersInBouquetCrossRef(crossRef: FlowersInBouquetCrossRef)

    @Transaction
    suspend fun insertFlowersInBouquet(flowersInBouquet: FlowersInBouquetRelation) {
        val bouquet = smartInsertBouquet(flowersInBouquet.bouquet)

        val allFlowers = getAllFlowers()

        flowersInBouquet.flowers.forEach { flowerInOrder ->
            val currentFlower = allFlowers.find { it.flowerName == flowerInOrder.flowerName }
            if (currentFlower == null || currentFlower.flowerCount < flowerInOrder.flowerCount)
                throw IllegalArgumentException("not enough flowers")
        }

        val crossRefs = flowersInBouquet.flowers.map { flowers ->
            val flowersId = smartInsertFlowerInBouquet(flowers)
            FlowersInBouquetCrossRef(
                bouquet,
                flowersId,
                flowers.flowerCount
            )
        }
        crossRefs.forEach {
            insertFlowersInBouquetCrossRef(it)
        }


    }

    @Query("SELECT * FROM flowers")
    suspend fun getAllFlowers(): List<Flowers>

    @Query("SELECT * FROM bouquet")
    suspend fun getAllBouquets(): List<Bouquet>

    @Query("SELECT * FROM bouquet_flowers_cross_ref")
    suspend fun getAllFlowersInBouquetsCrossRef(): List<FlowersInBouquetCrossRef>


    @Query("SELECT * FROM bouquet WHERE id = :bouquetId")
    suspend fun getBouquetById(bouquetId: Long): Bouquet?

    @Query("SELECT * FROM flowers WHERE id = :flowerId")
    suspend fun getFlowersById(flowerId: Long): Flowers

    @Transaction
    suspend fun getBouquetWithFlowers(bouquetId: Long): FlowersInBouquetRelation? {
        return try {
            val bouquet = getBouquetById(bouquetId) ?: throw IllegalArgumentException("Bouquet not found")
            val crossRef = getAllFlowersInBouquetsCrossRef()
            val flowersInBouquet = crossRef.filter { it.bouquetId == bouquet.id }
            val flowersIds = flowersInBouquet.filter { it.bouquetId == bouquet.id }.map { it.flowerId }
            val flowers = flowersIds.map { getFlowersById(it) }
            FlowersInBouquetRelation(bouquet, flowers)
        } catch (e: Exception){
            println(e.message)
            null
        }

    }

    @Update
    suspend fun updateFlowerCount(flowers: Flowers)

    @Delete
    suspend fun deleteBouquet(bouquet: Bouquet)

    @Transaction
    suspend fun smartDeleteBouquet(bouquet: Bouquet){
        val bouquets = getAllBouquets()
        bouquets.find { it.bouquetName == bouquet.bouquetName }?.let { bouquet
            if (bouquet.countBouquetInOrder > 1) {
                insertBouquet(bouquet.copy(countBouquetInOrder = bouquet.countBouquetInOrder - 1))
            } else {
                deleteBouquet(bouquet)
            }
        }
    }

    @Query("DELETE FROM bouquet_flowers_cross_ref WHERE bouquetId = :bouquetId")
    suspend fun deleteCrossRefByBouquet(bouquetId: Long)
    @Transaction
    suspend fun boughtBouquet(bouquetId: Long) {
        try {
            val bouquet = getBouquetById(bouquetId)?: throw IllegalArgumentException("Bouquet not found")
            val allFlowers = getAllFlowers()

            val crossRef = getAllFlowersInBouquetsCrossRef()
            val flowersInBouquet = crossRef.filter { it.bouquetId == bouquet.id }
            flowersInBouquet.forEach { crossRef ->
                val flowerInOrder = allFlowers.find { it.id == crossRef.flowerId }
                if (flowerInOrder != null) {
                    println("this block is work")
                    val countToRemoveFromOrder = crossRef.flowerCountInBouquet
                    if (flowerInOrder.flowerCount >= countToRemoveFromOrder) {
                        val updatedFlower =
                            flowerInOrder.copy(flowerCount = flowerInOrder.flowerCount - countToRemoveFromOrder)

                        println("updatedFlower $updatedFlower")
                        updateFlowerCount(updatedFlower)

                    }
                }
            }
            smartDeleteBouquet(bouquet)
//            deleteCrossRefByBouquet(bouquet.id)
            println("Покупка оформлена, цветы списаны со склада!")
        } catch (e: Exception){
            println(e.message)
        }


    }


}
