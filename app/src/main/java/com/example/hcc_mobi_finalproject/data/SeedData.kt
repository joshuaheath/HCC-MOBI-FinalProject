package com.example.hcc_mobi_finalproject.data

import com.example.hcc_mobi_finalproject.data.entity.Shop


/* TASK FOR KAMALI - Prepare the 15-20 points of interest (id, name, address, category, description, latitude, longitude)

    NOTE/HINT: Check out ui/screens/FavoritesScreen.kt. Zack Got the names of the locations we have on discord
    you can use that as a refrence but you need to double check that the data is accurate
    and that you add the latitude and longitude
 */
val seedShops = listOf(
    Shop(
        id = 1, // For each item just add one
        name = "Shop name",
        address = "123 Example St, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Short description",
        latitude = 44.6488,
        longitude = -63.5752,
    ),
    // add more here
)