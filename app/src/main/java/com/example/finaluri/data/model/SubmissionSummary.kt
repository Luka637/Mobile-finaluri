package com.example.finaluri.data.model

// კონტაქტის ფორმის მონაცემების მოდელი
data class SubmissionSummary(
    val name: String = "", // სახელი
    val surname: String = "", // გვარი
    val email: String = "", // ელ-ფოსტა
    val phone: String = "", // ტელეფონი
    val message: String = "", // შეტყობინება
    val timestamp: String = "" // დროის ნიშნული (საქართველოს დროით, GMT+4 ბარემ)
)