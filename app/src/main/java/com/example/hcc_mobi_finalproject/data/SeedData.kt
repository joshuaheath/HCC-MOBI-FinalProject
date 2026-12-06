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
        name = "EB Games",
        address = "7001 Mumford Rd, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "All-rounder, sells mostly things relating to video games, but also offers card packs, booster boxes, deck boxes and card sleeves/protectors",
        latitude = 44.6494754286641,
        longitude = -63.61776984902436,
    ),
    Shop(
        id = 2,
        name = "WaveBreak Trading Cards & Collectibles",
        address = "5687 West St Suite 280, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Good establishment if you're looking to buy card singles, they always keep a great stock and a somewhat cozy vibe.",
        latitude = 44.65341005677661,
        longitude = -63.590057306025166,
    ),
    Shop(
        id = 3,
        name = "The Deck Box",
        address = "1980 Brunswick St, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "The premier card shop in downtown Halifax, sells anything card related you can think or dream of, they even have areas for casual play",
        latitude = 44.65063811627495,
        longitude = -63.57897213142658,
    ),
    Shop(
        id = 4,
        name = "Strictly Singles Sports Cards",
        address = "3200 Kempt Road #104, Halifax, NS",
        category = "Sports", // This is where its either TCG or Sports
        description = "Labelled and branded as a sports card store but also sells Pokemon and Magic packs/bundles. Also sometimes host tournament where the winner gets store credit.",
        latitude = 44.65925591570785,
        longitude = -63.60708878222,
    ),
    Shop(
        id = 5,
        name = "HFX Games and Collectibles",
        address = "380 Pleasant St, Dartmouth, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "The name speaks for itself, this is a store that a boatload of game related things, whether it be boardgames, things for Warhammer and trading cards, they even seem to hav an instore play area.e",
        latitude = 44.64847790820851,
        longitude = -63.54625504644473,
    ),
    Shop(
        id = 6,
        name = "Brewed Battles",
        address = "2959 Oxford St, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Trading Card shop that also doubles as a cafe!",
        latitude = 44.65346579538284,
        longitude = -63.608299729436915,
    ),
    Shop(
        id = 7,
        name = "East Coast Trading Cards",
        address = "3476 Wolfe Crescent #3, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Very heavy focus on Pokemon cards, they also make their own in store mystery packs.",
        latitude = 44.6585854517383,
        longitude = -63.61844355649574,
    ),
    Shop(
        id = 8,
        name = "D&M Sportscards Ltd",
        address = "201 Chain Lake Dr, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Sports card shop through and through but also carry Pokemon cards.",
        latitude = 44.649356676100425,
        longitude = -63.677136036586646,
    ),
    Shop(
        id = 9,
        name = "Fact or Fiction Games",
        address = "163 Portland St, Dartmouth, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Excellent games shop that has a nice little focus on TCGs. If you're looking for the HRM home of Digimon or a cosy comfortable MTG experience this is your spot!",
        latitude = 44.6677091277688,
        longitude = -63.56471166327657,
    ),
    Shop(
        id = 10,
        name = "Strange Adventures Comics & Curiosities",
        address = "5110 Prince St, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "A comic book and action figure store mostly, but they also offer some good MTG product.",
        latitude = 44.64777687170562,
        longitude = -63.57155863237465,
    ),
    Shop(
        id = 11,
        name = "782 Sports Cards",
        address = "169 Main St, Dartmouth, NS",
        category = "Sports", // This is where its either TCG or Sports
        description = "Great selection of sports memorabilia priced fairly. The go to sports card shop in Dartmouth",
        latitude = 44.68280430559366,
        longitude = -63.536211547277674,
    ),
    Shop(
        id = 12,
        name = "EB Games",
        address = "201 Chain Lake Dr, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Offers everything EB Games usually has have but with a wider inventory and MTG singles",
        latitude = 44.649939244607026,
        longitude = -63.67698255769559,
    ),
    Shop(
        id = 13,
        name = "EG Games",
        address = "Mic Mac Mall, 21 Micmac Blvd, Dartmouth, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Similar to EB Games in the shopping centre but with more focus on Pokemon cards.",
        latitude = 44.68594772790202,
        longitude = -63.559182622220675,
    ),
    Shop(
        id = 14,
        name = "Monster Comic Lounge",
        address = "2089 Gottingen St, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Cool place  with lots of comics and geeky stuff but most importantly, an amazing selection of Magic cards",
        latitude = 44.65170288749919,
        longitude = -63.58273801983812,
    ),
    Shop(
        id = 15,
        name = "Halifax Marriott Harbourfront Hotel",
        address = "1919 St, Halifax, NS",
        category = "Event", // This is where its either TCG or Sports
        description = "Actually a pretty high quality hotel but FacetoFace Games, one of the biggest card retailers in Canada holds events here",
        latitude = 44.65116236752048,
        longitude = -63.57345038791482,
    ),
    Shop(
        id = 16,
        name = "Nova Scotia HobbyCon",
        address = "7101 Chebucto Rd, Suite 2A, Halifax, NS",
        category = "TCG", // This is where its either TCG or Sports
        description = "Hobby Con unites hobby enthusiasts through conventions, fostering friendships and knowledge sharing in the vibrant world of the Hobby community. One of those hobbies being trading cards.",
        latitude = 44.6453257863014,
        longitude = -63.620497864758384,
    ),
    Shop(
        id = 17,
        name = "Zatzman Sportsplex,",
        address = "110 Wyse Rd, Dartmouth, NS",
        category = "Event", // This is where its either TCG or Sports
        description = "A big sports centre in dartmouth, but the Halifax Sport Card Expo is hosted their.",
        latitude = 44.66959313686078,
        longitude = -63.57547008912248,
    ),
)