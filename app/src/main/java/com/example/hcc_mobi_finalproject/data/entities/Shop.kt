package com.example.hcc_mobi_finalproject.data.entities

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class Shop(
    @PrimaryKey val id: Int,
    val name: String,
    val address: String,
    val category: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
)
