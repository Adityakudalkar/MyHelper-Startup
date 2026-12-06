package com.example.myhelper.data

data class RowItem(val title: String, val subtitle: String, val status: String)

data class Worker(
    val id: String,
    val name: String,
    val skill: String,
    val distanceKm: Float,
    val rating: Float,
    val reviews: Int,
    val verified: Boolean,
    val experience: String
)

object DummyData {
    val workers = listOf<Worker>()
    val reviews = listOf<RowItem>()
}
