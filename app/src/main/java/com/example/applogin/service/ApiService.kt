package com.example.applogin.service

import com.example.applogin.model.Usuario
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("/cadasto")
    fun cadastrarUsuario(
       @Body usuario : Usuario

    ): Call<Usuario>
}