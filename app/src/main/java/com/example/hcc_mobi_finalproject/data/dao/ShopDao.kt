package com.example.hcc_mobi_finalproject.data.dao

import androidx.room3.Dao
import androidx.room3.Database
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.RoomDatabase
import com.example.hcc_mobi_finalproject.data.entities.Shop


@Dao
interface ShopDao {
    @Query("SELECT * FROM shop")
    suspend fun getAll(): List<Shop> //Endpoint/function to get all shops

    @Query("SELECT * FROM shop WHERE id IN (:shopIds)")
    suspend fun loadAllByIds(shopIds: IntArray): List<Shop>

    // Query for the find by name
    @Query(
        """
        SELECT * FROM shop
        WHERE name LIKE :name LIMIT 1
        """
    )

    //if you need to find a shop by name
    suspend fun findByName(name: String): Shop

    @Insert
    suspend fun insertAll(vararg users: Shop)

    @Delete
    suspend fun delete(user: Shop)

    @Database(entities = [Shop::class], version = 1)
    abstract class AppDatabase : RoomDatabase() {
        abstract fun shopDao(): ShopDao
    }
}