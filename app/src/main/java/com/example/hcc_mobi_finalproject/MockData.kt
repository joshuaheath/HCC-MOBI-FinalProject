package com.example.hcc_mobi_finalproject.data

import com.example.hcc_mobi_finalproject.data.entity.Shop

/*
    temporary (jason, sec. 2 - marker info)
    adding a few shops manually
    delete this file once MainViewModel sees real list
*/

val mockShops = listOf(
    Shop(
        id = 100,
        name = "The Deck Box",
        address = "1980 Brunswick St, Halifax, NS, B3J2G7",
        category = "TCG",
        description = "Various TCG games with an active event schedule.",
        latitude = 44.6506,
        longitude = -63.5790,
    ),
    Shop(
        id = 101,
        name = "Strictly Singles Sports Cards",
        address = "3200 Kempt Rd, #104, Halifax, NS, B3K4X1",
        category = "SPORTS",
        description = "Selling sports cards and sports cards accessories.",
        latitude = 44.6592,
        longitude = -63.6070,
    ),
)