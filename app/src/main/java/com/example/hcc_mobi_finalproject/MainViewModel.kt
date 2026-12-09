/*
MainViewModel.kt
OWNER: Jason
Add code to retrieve and store the device location.

HINT: Check out either my repo in the discord in the 'resources' channel or your own Weather app, dont re-invent the wheel
feel free to ask me questions if you get lost, you got this -Josh
*/
package com.example.hcc_mobi_finalproject

import android.Manifest
import android.app.Application
import android.content.pm.PackageManager
import android.location.Location
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.lifecycle.AndroidViewModel
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.example.hcc_mobi_finalproject.data.AppDatabase
import com.example.hcc_mobi_finalproject.data.entity.Shop
import com.example.hcc_mobi_finalproject.data.seedShops
import android.util.Log
import com.example.hcc_mobi_finalproject.data.entity.Favorite

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val fusedLocationClient =
        LocationServices.getFusedLocationProviderClient(application)

    var currentLocation by mutableStateOf<Location?>(null)
        private set

    // Shop list state
    var shops by mutableStateOf<List<Shop>>(emptyList())
        private set

    // saved favourite shops for the favourites screen
    var favouriteShops by mutableStateOf<List<Shop>>(emptyList())
        private set

    init {
        loadShopLocations()
        refreshFavourites() // Ensures the favorites state is correct from the start
    }
    // (jason) 5.3 re-reads the saved favourites from the database.
    // Call this after anything that changes the favourites table
    // NOTE : we have inconsistently used American and British spellings of "favourite/favorite"
    // while it's easy enough with AndroidStudio auto-corrections, we may consider uniformity later
    fun refreshFavourites() {
        viewModelScope.launch {
            val db = AppDatabase.getInstance(getApplication<Application>())

            // favorite rows only hold the shop's id, so get the ids first
            val favouriteIds = db.favoriteDao().getAll().map { it.id }.toIntArray()

            // then loop up full shops for those ids
            favouriteShops = db.shopDao().loadAllByIds(favouriteIds)
        }
    }

    // true if this shop is in the saved list
    fun isFavourite(shopId: Int): Boolean {
        return favouriteShops.any { it.id == shopId }
    }

    // saves the shop if it isn't saved, removes it if it is
    fun toggleFavourite(shop: Shop) {
        viewModelScope.launch {
            val db = AppDatabase.getInstance(getApplication<Application>()).favoriteDao()

            if (isFavourite(shop.id)) {
                db.delete(Favorite(id = shop.id))
            } else {
                db.insertAll(Favorite(id = shop.id))
            }

            refreshFavourites() // reload the list so the heart redraws
        }
    }
// Note: These would ideally instead be one mutableMap or some similar data structure for maintainability,
//       but working with those in Jetpack is confusing so we're using two bools for now
    var showTcg by mutableStateOf<Boolean>(true)
    var showSports by mutableStateOf<Boolean>(true)

    fun fetchLocation() {
        val context = getApplication<Application>()

        val hasFine = ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val hasCoarse = ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        if (!hasFine && !hasCoarse) return

        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { location ->
                currentLocation = location
            }
    }

    fun loadShopLocations() { //Kamali added this
        viewModelScope.launch {
            val context = getApplication<Application>()
            val db = AppDatabase.getInstance(context)

            if (db.shopDao().getAll().isEmpty()) { //just for testing
                db.shopDao().insertAll(*seedShops.toTypedArray())
            }

            shops = db.shopDao().getAll()


            if (shops.isEmpty()) { //logging for testing
                Log.w("MainViewModel", "No shops found in database")
            } else {
                shops.forEach { shop ->
                    Log.d(
                        "MainViewModel",
                        "Shop: ${shop.id} - ${shop.name} (${shop.category})"
                    )
                }
            }
        }
    }

    /* TODO (Kamali): Load shops into the ViewModel

    fun getShopLocations () {

       1. Get the database: AppDatabase.getInstance(<context>).
          MainViewModel has no context yet. Change it to AndroidViewModel(application)
          and update where it's created (probably MainActivity) so the app still compiles.

       2. Add a state list of shops (same style as currentLocation).

       3. Add a function that loads them: call shopDao().getAll() inside
          viewModelScope.launch (it's a suspend function).
          If seeding is set up, seed first and then load, in the same coroutine,
          or you may read an empty table.

       4. Call that function when the ViewModel starts (init block).

       Done when: the shop list in the ViewModel has data when the app runs.
       Don't edit AppDatabase, the DAOs, or the entities. Ask Joshua if something looks wrong there.
    */

}