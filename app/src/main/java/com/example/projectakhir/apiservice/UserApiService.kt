package com.example.projectakhir.apiservice

import com.example.projectakhir.R
import retrofit2.http.Body
import retrofit2.http.POST

interface UserApiService {
    @POST("register")
    suspend fun postRegister(
        @Body dataRegister: DataRegister
    ): retrofit2.Response<Void>
    @POST("login")
    suspend fun postLogin(
        @Body dataLogin: LoginRequest
    ): retrofit2.Response<LoginRequest>
}