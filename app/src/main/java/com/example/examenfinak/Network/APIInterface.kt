package com.example.examenfinak.Network

import retrofit2.http.GET

interface APIInterface {
    @GET("/jokes/random")
    suspend fun getJoke(): RespuestaAPI
}
