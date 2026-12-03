package com.example.hcc_mobi_finalproject.data

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.example.hcc_mobi_finalproject.data.dao.FavoriteDao
import com.example.hcc_mobi_finalproject.data.dao.ShopDao
import com.example.hcc_mobi_finalproject.data.entity.Favorite
import com.example.hcc_mobi_finalproject.data.entity.Shop


@Database(entities = [Shop::class, Favorite::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun shopDao(): ShopDao
    abstract fun favoriteDao(): FavoriteDao
}

/* You can create a database object using the following code below

val db =
Room.databaseBuilder<AppDatabase>(applicationContext, "database-name")
    .setDriver(AndroidSQLiteDriver())
    .build()

 */