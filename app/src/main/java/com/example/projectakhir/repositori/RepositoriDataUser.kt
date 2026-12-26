package com.example.projectakhir.repositori

import com.example.projectakhir.apiservice.UserApiService
import com.example.projectakhir.modeldata.DataRegister
import com.example.projectakhir.modeldata.LoginRequest
import com.example.projectakhir.modeldata.LoginResponse
import com.example.projectakhir.modeldata.UserProfileResponse
import retrofit2.Response

interface RepositoriDataUser {

    suspend fun postRegister(
        dataRegister: DataRegister
    ): Response<Void>

    suspend fun postLogin(
        dataLogin: LoginRequest
    ): Response<LoginResponse>

    suspend fun getMe(): Response<UserProfileResponse>
}

class JaringanRepositoriDataUser(
    private val serviceApiUser: UserApiService
) : RepositoriDataUser {

    override suspend fun postRegister(
        dataRegister: DataRegister
    ): Response<Void> =
        serviceApiUser.postRegister(dataRegister)

    override suspend fun postLogin(
        dataLogin: LoginRequest
    ): Response<LoginResponse> =
        serviceApiUser.postLogin(dataLogin)

    override suspend fun getMe(): Response<UserProfileResponse> =
        serviceApiUser.getMe()
}