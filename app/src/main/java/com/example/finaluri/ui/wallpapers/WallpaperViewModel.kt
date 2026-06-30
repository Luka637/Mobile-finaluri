package com.example.finaluri.ui.wallpapers

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.finaluri.data.model.Wallpaper

import com.google.firebase.database.FirebaseDatabase

// ფონური სურათების მონაცემების მართვის ViewModel
class WallpaperViewModel : ViewModel() {

    // სურათების სიის LiveData
    private val _wallpapersList = MutableLiveData<List<Wallpaper>>()
    val wallpapersList: LiveData<List<Wallpaper>> = _wallpapersList

    init {
        // მონაცემების ჩატვირთვა ინიციალიზაციისას
        fetchWallpapers()
    }

    // Firebase-დან სურათების სიის წამოღება რეალურ დროში დინამიურად
    private fun fetchWallpapers() {
        // Firebase ბაზის დაკავშირება
        val database =
            FirebaseDatabase.getInstance("https://mobile-finaluri-default-rtdb.europe-west1.firebasedatabase.app")
        val ref = database.getReference("wallpapers")

        // დინამიური დაკვირვება ცვლილებებზე
        ref.addValueEventListener(object : com.google.firebase.database.ValueEventListener {
            override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                val list = mutableListOf<Wallpaper>()
                // თითოეული სურათის მონაცემის წამოღება
                for (child in snapshot.children) {
                    val wallpaper = child.getValue(Wallpaper::class.java)
                    if (wallpaper != null) {
                        list.add(wallpaper)
                    }
                }
                // სიის განახლება
                _wallpapersList.value = list
            }

            override fun onCancelled(error: com.google.firebase.database.DatabaseError) {
                // შეცდომების დამუშავება
            }
        })
    }
}