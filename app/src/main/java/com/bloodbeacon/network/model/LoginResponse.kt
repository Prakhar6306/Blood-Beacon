package com.bloodbeacon.network.model

data class LoginResponse(
    val success: Boolean,
    val token: String?,
    val user: User?
)
