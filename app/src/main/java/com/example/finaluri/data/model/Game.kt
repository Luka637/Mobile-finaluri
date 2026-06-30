package com.example.finaluri.data.model

// თამაშის მონაცემების კლასი
data class Game(
    val id: Int = 0, // უნიკალური აიდი
    val title: String = "", // დასახელება
    val description: String = "", // აღწერა
    val imageUrl: String = "", // სურათის ლინკი
    val actionUrl: String = "" // მოქმედების ლინკი, ანუ ღილაკზე დაჭერისას რა ქნას
)