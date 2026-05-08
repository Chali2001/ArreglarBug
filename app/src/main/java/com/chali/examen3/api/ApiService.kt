package com.chali.examen3.api

import com.chali.examen3.models.LoginRequest
import com.chali.examen3.models.Reserva
import com.chali.examen3.models.Usuari
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @POST("login")
    suspend fun login(@Body loginRequest: LoginRequest) : Response<Usuari>

    @GET("/reserves/usuari/{idusuari}")
    suspend fun getReservesUsuari(@Path("idusuari") idusuari: Int) : Response<List<Reserva>>
}