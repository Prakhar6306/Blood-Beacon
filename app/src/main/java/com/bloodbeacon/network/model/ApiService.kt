package com.bloodbeacon.network

import com.bloodbeacon.network.model.*
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {

    // 🔐 LOGIN API
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    // 🩸 REQUEST BLOOD API
    @POST("request-blood")
    suspend fun requestBlood(
        @Body request: BloodRequest
    ): Response<ApiResponse>


    data class ApiResponse(
        val success: Boolean,
        val message: String
    )

}
