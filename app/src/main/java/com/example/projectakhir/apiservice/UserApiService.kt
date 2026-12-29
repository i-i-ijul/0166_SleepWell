package com.example.projectakhir.apiservice

import com.example.projectakhir.modeldata.DataRegister
import com.example.projectakhir.modeldata.LoginRequest
import com.example.projectakhir.modeldata.LoginResponse
import com.example.projectakhir.modeldata.RefreshTokenRequest
import com.example.projectakhir.modeldata.RefreshTokenResponse
import com.example.projectakhir.modeldata.UserProfileResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface UserApiService {

    @POST("register")
    suspend fun postRegister(
        @Body dataRegister: DataRegister
    ): Response<Void>

    @POST("login")
    suspend fun postLogin(
        @Body dataLogin: LoginRequest
    ): Response<LoginResponse>

    @POST("refresh")
    suspend fun postRefreshToken(
        @Body request: RefreshTokenRequest
    ): Response<RefreshTokenResponse>


    @POST("logout")
    suspend fun postLogout(): Response<Void>


    @GET("me")
    suspend fun getMe(): Response<UserProfileResponse>
}
