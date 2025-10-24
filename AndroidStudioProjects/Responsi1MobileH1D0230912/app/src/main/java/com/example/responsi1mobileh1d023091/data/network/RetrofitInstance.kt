package com.example.responsi1mobileh1d023091.data.network

import com.example.responsi1mobileh1d023091.utils.Constants
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("X-Auth-Token", "e2f71648e076441aae1ae41acca4da5a")
                .build()
            chain.proceed(request)
        }.build()

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.football-data.org/v4/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    val api: FootballApi by lazy {
        retrofit.create(FootballApi::class.java)
    }
}
