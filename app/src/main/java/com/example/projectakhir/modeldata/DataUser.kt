package com.example.projectakhir.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataUser(
    val id_user: Int,
    val nama: String,
    val email: String,
    val role: String,
    val total_poin: Int
)

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class LoginResponse(
    val message: String,
    val token: String,
    val refreshToken: String,
    val user: DataUser
)

@Serializable
data class RegisterRequest(
    val nama: String,
    val email: String,
    val password: String
)

@Serializable
data class RegisterResponse(
    val message: String,
    val data: DataUser
)

@Serializable
data class DataRegister(
    val nama: String = "",
    val email: String = "",
    val password: String = ""
)

@Serializable
data class UserProfileResponse(
    val success: Boolean,
    val message: String,
    val data: DataUser
)