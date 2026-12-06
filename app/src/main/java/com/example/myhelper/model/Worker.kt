package com.example.myhelper.model

data class Worker(
    val id: String,
    val name: String,
    val skill: String,
    val rating: Float,
    val reviews: Int,
    val distanceKm: Double,
    val lat: Double,
    val lng: Double,
    val verified: Boolean,
    val experience: String
)