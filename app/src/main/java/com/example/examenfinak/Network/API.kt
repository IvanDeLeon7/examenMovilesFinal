package com.example.examenfinak.Network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class API {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.chucknorris.io/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}