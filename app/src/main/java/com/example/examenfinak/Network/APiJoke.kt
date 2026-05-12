package com.example.examenfinak.Network

import kotlin.jvm.java

class APiJoke {
    private val api = RetrofitHelper.retrofit.create(APIInterface::class.java)
    suspend fun getJoke(): RespuestaAPI {
        return api.getJoke()
    }
}