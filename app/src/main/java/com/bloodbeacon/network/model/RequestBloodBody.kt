package com.bloodbeacon.network.model

data class RequestBloodBody(
    val bloodType: String,
    val quantity: Int,
    val urgency: String,
    val location: String
)
