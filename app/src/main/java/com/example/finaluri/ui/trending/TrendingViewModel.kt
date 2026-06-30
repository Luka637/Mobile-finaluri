package com.example.finaluri.ui.trending

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.finaluri.data.model.Game

import com.google.firebase.database.FirebaseDatabase

// ტრენდული თამაშების მონაცემების მართვის ViewModel
class TrendingViewModel : ViewModel() {

    // თამაშების სიის LiveData
    private val _trendingGames = MutableLiveData<List<Game>>()
    val trendingGames: LiveData<List<Game>> = _trendingGames

    init {
        // მონაცემების წამოღება ბაზიდან ინიციალიზაციისას
        fetchTrendingGames()
    }

    // Firebase-დან თამაშების სიის წამოღება რეალურ დროში
    private fun fetchTrendingGames() {
        // Firebase-თან დაკავშირება რეგიონალური ლინკით (ანუ ევროპაში შევქმენი მე, რავი ახლოს როა უფრო ვიდრე ამერიკა)
        val database =
            FirebaseDatabase.getInstance("https://mobile-finaluri-default-rtdb.europe-west1.firebasedatabase.app")
        val ref = database.getReference("games")

        // დინამიური დაკვირვება მონაცემების ცვლილებაზე
        ref.addValueEventListener(object : com.google.firebase.database.ValueEventListener {
            override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                val list = mutableListOf<Game>()
                // ბაზიდან წამოღებული თითოეული ობიექტის დამუშავება
                for (child in snapshot.children) {
                    val game = child.getValue(Game::class.java)
                    if (game != null) {
                        list.add(game)
                    }
                }
                // LiveData-ს განახლება ახალი სიით
                _trendingGames.value = list
            }

            override fun onCancelled(error: com.google.firebase.database.DatabaseError) {
                // შეცდომების დამუშავება
            }
        })
    }
}