package com.example.projectakhir.modeldata

data class RefreshTokenRequest(
    val refreshToken: String
)

data class RefreshTokenResponse(
    val message: String,
    val token: String,
    val refreshToken: String
)