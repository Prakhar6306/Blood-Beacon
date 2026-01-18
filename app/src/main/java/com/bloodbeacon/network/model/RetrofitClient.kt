package com.bloodbeacon.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // ⚠️ CHANGE PORT IF YOUR BACKEND USES DIFFERENT ONE
    private const val BASE_URL = "http://192.168.1.41:5000/api/"


    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
