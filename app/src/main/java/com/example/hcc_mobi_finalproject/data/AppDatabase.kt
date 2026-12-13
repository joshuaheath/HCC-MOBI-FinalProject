package com.example.hcc_mobi_finalproject.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.hcc_mobi_finalproject.data.dao.FavoriteDao
import com.example.hcc_mobi_finalproject.data.dao.ShopDao
import com.example.hcc_mobi_finalproject.data.entity.Favorite
import com.example.hcc_mobi_finalproject.data.entity.Shop


@Database(entities = [Shop::class, Favorite::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun shopDao(): ShopDao
    abstract fun favoriteDao(): FavoriteDao


    // Helper Object to get the database instance
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // Returns an instance of the database so you can call things like db.shopDao().getAll()
        fun getInstance(context: Context): AppDatabase {

            // if the Database exsist already return it
            val existingDb = INSTANCE
            if (existingDb != null) {
                return existingDb
            }

            // if Db is not yet created so we lock it and return it
            return synchronized(this){

                // check again inside lock in case another thread tried creating an db instance
                val existingDbInsideLock = INSTANCE

                // if it's not null, return it
                if (existingDbInsideLock != null) {
                    existingDbInsideLock
                } else {
                    // Build the database
                    val newDb = Room.databaseBuilder<AppDatabase>(context.applicationContext, "ShopsDB")
                        .setDriver(AndroidSQLiteDriver())
                        .build()

                    // Saves it to the companion object property
                    INSTANCE = newDb
                    newDb
                }
            }
        }
    }
}

