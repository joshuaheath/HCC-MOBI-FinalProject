package com.example.hcc_mobi_finalproject.data.dao

import androidx.room3.Dao
import androidx.room3.Database
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.RoomDatabase
import com.example.hcc_mobi_finalproject.data.entities.Favorite

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorite")

    //Endpoint/function to get all shops ids that a favorited
    suspend fun getAll(): List<Favorite>

    @Query("SELECT * FROM favorite WHERE id IN (:favoriteShopIds)")
    suspend fun loadAllByIds(favoriteShopIds: IntArray): List<Favorite>


    @Insert
    suspend fun insertAll(vararg users: Favorite)

    @Delete
    suspend fun delete(user: Favorite)

    @Database(entities = [Favorite::class], version = 1)
    abstract class AppDatabase : RoomDatabase() {
        abstract fun favoriteDao(): FavoriteDao
    }
}