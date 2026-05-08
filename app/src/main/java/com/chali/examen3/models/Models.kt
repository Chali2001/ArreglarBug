package com.chali.examen3.models

data class LoginRequest(
    val nom: String,
    val password: String
)

data class Usuari(
    val id: Int,
    val nom: String,
    val rol: String,
    val password: String
)


data class Material(
    val id: Int,
    val descripcio: String,
    val imatge: String
)

data class Reserva(
    val idusuari: Int,
    val idmaterial: Int,
    val datareserva: String,
    val datafinal: String,

    val descripcio: String? = null,
    val imatge: String? = null
)